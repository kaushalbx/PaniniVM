package dev.panini.compiler

import dev.panini.execution.historyParticipantValues

import dev.panini.execution.ExecutionExpression
import dev.panini.execution.ExecutionError
import dev.panini.execution.bindingName
import dev.panini.execution.SanskritValue
import dev.panini.execution.semanticallyEquals
import dev.panini.core.Karaka
import java.util.LinkedHashMap

internal val participantGroupOperations = setOf("सङ्ख्यायोजनम्", "सङ्ख्यावियोगः", "सङ्ख्यागुणनम्",
    "सङ्ख्याहरणम्", "सङ्ख्याशेषः", "सङ्ख्यागणनम्", "सूच्याकारः", "सूचीसंयोगः")
/** History key holding every completed action in order: प्रथमं फलम् with no action named. */
const val ANY_ACTION_RESULT = "@phala"
/** Where a condition leaves its truth value, for an enclosing loop. */
internal const val CONDITION_RESULT = "__pvm_condition_result"

/** Mutable execution context shared by all methods in one generated program invocation. */
class CompiledProgramRuntime private constructor(
    private val maxConditionIterations: Long?,
) {
    constructor() : this(null)
    constructor(maxConditionIterations: Long) : this(maxConditionIterations.also {
        require(it > 0L) { "The compiled condition-loop budget must be positive." }
    } as Long?)
    constructor(initialValues: Map<String, SanskritValue>) : this(null) {
        values.putAll(initialValues)
    }

    private val values = LinkedHashMap<String, SanskritValue>()
    private val parameterFrames = ArrayDeque<ParameterFrame>()
    private var resultEpoch = Any()
    // Runtime history is separate from user variables and LastResult. Records
    // must be emitted only after an action actually completes successfully.
    private data class CompletedAction(
        val result: SanskritValue,
        val participants: Map<dev.panini.core.Karaka, List<SanskritValue>>,
    )
    private val actionResults = LinkedHashMap<String, MutableList<CompletedAction>>()
    private var conditionIterations = 0L
    private var breakRequested = false
    private var reportedCondition: Boolean? = null

    fun isBreakRequested(): Boolean = breakRequested

    fun markCallInLoop() { parameterFrames.lastOrNull()?.calledInLoop = true }

    fun isCalledInLoop(): Boolean = parameterFrames.any { it.calledInLoop }

    fun isProcedureReturnRequested(): Boolean =
        parameterFrames.lastOrNull { it.savedBindings == null }?.returnRequested == true

    fun isProcedureExitRequested(): Boolean = breakRequested || isProcedureReturnRequested()

    fun requestProcedureReturn(value: SanskritValue) {
        val owner = parameterFrames.lastOrNull { it.savedBindings == null }
            ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
                "A procedure return requires an active procedure frame.")
        storeValue("LastResult", value)
        owner.returnRequested = true
    }

    fun resolveRecordReference(value: SanskritValue): SanskritValue {
        val name = (value as? SanskritValue.Shabda)?.text
            ?: throw IllegalArgumentException("An intermediate genitive field must name a record.")
        return runtimeValue(name) as? SanskritValue.Rupa
            ?: throw IllegalArgumentException("No record named '$name' exists for the nested genitive reference.")
    }

    fun consumeBreak(): Boolean = breakRequested.also { breakRequested = false }

    fun requestBreak(): SanskritValue = SanskritValue.Shabda("विजयः").also {
        breakRequested = true
        storeValue("LastResult", it)
    }

    fun clearReportedCondition() {
        reportedCondition = null
    }

    fun requireReportedCondition(): Boolean = reportedCondition
        ?: throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE,
            "A compiled फल-controlled loop body must produce a truth value.",
        )

    fun enterConditionIteration() {
        val limit = maxConditionIterations
        if (limit != null && conditionIterations >= limit) {
            throw CompiledExecutionLimitExceededException(limit)
        }
        conditionIterations++
    }

    fun checkCollectionIteration(index: SanskritValue) {
        val iteration = (index as SanskritValue.Sankhya).value
        val limit = maxConditionIterations
        if (limit != null && iteration > limit) throw CompiledExecutionLimitExceededException(limit)
    }

    fun enterFrame(names: Array<String>, argumentValues: Array<SanskritValue>) {
        enterFrame(names, argumentValues, positionalAliases = true)
        // A procedure without parameters is a named part of its caller: what it sets stays with the caller.
        if (names.isNotEmpty()) beginCall()
    }

    /**
     * A call owns the values it assigns (as in the interpreter): its caller's values are restored when it
     * returns, except program state, the values the program had before its outermost call. Action history
     * is discourse, not a value: what the call did stays known to its caller.
     */
    private fun beginCall() {
        val frame = parameterFrames.removeLast()
        val programNames = parameterFrames.lastOrNull { it.callerState != null }?.callerState?.programNames
            ?: values.keys.toSet()
        parameterFrames.addLast(frame.copy(callerState = CallerState(LinkedHashMap(values), programNames)))
    }

    private fun endCall(state: CallerState) {
        val program = values.filterKeys { it in state.programNames && it != "LastResult" }
        val result = values["LastResult"]
        values.clear()
        values.putAll(state.values)
        values.putAll(program)
        if (result != null) values["LastResult"] = result
    }

    fun enterTypedFrame(names: Array<String>, argumentValues: Array<SanskritValue>, types: Array<String>) {
        val ordered = try {
            dev.panini.execution.TypedParticipantBinding.orderValues(
                types.map(dev.panini.execution.PrakriyaValueType::valueOf), argumentValues.toList())
        } catch (failure: IllegalArgumentException) {
            throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
                failure.message ?: "Invalid procedure inputs.")
        }
        enterFrame(names, ordered.toTypedArray())
    }

    private fun enterFrame(names: Array<String>, argumentValues: Array<SanskritValue>, positionalAliases: Boolean) {
        require(names.size == argumentValues.size) {
            "Compiled saṃjñā argument values must match its parameter count."
        }
        val parameterValues = linkedMapOf<String, SanskritValue>()
        val aliases = linkedMapOf<String, Set<String>>()
        names.indices.forEach { index ->
            val group = if (positionalAliases) setOf(names[index],
                dev.panini.execution.PrakriyaAstArgumentBinder.referenceKey(index)) else setOf(names[index])
            group.forEach { name -> parameterValues[name] = argumentValues[index]; aliases[name] = group }
        }
        parameterFrames.addLast(ParameterFrame(parameterValues, resultEpoch, aliases = aliases))
    }

    /** A caller's existing discourse result does not satisfy a callee's contract. */
    fun requireProcedureResult(kind: String) {
        val frame = parameterFrames.lastOrNull()
            ?: error("No compiled procedure frame is active.")
        if (frame.resultEpoch === resultEpoch) throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE, "Procedure declared a result but produced none.")
        CompilerValueOperations.requireResultKind(loadValue("LastResult"), kind)
    }

    fun requireParameterSchema(name: String, schema: String, fields: Array<String>) {
        if (dev.panini.execution.PrakriyaValueClassifier.fitsSchema(loadValue(name), schema, fields.toList())) return
        val message = dev.panini.execution.PrakriyaDiagnostics.parameterType(
            dev.panini.execution.PrakriyaParameter(name, dev.panini.execution.PrakriyaValueType.RUPA, schema = schema))
        throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, message, diagnostic =
            dev.panini.execution.ExecutionDiagnostic("PROCEDURE_ARGUMENT_TYPE_MISMATCH", message))
    }

    fun requireProcedureResultSchema(schema: String, fields: Array<String>) {
        requireProcedureResult("RECORD")
        val result = loadValue("LastResult") as SanskritValue.Rupa
        if (result.schema != schema || result.fields.keys != fields.toSet()) {
            throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
                "Procedure must return schema '$schema' with fields ${fields.toList()}, " +
                    "not '${result.schema}' with fields ${result.fields.keys}.")
        }
    }

    private val faultStack = ArrayDeque<SanskritValue?>()

    /** `A … अन्यथा B`: A failed with [failure]; its message is दोष while B runs. */
    fun bindFault(thrown: Throwable) {
        val failure = if (thrown is StackOverflowError) PaniniRuntime.callStackExhausted() else thrown
        caught = failure
        faultStack.addLast(values[dev.panini.execution.FAULT_NAME])
        values[dev.panini.execution.FAULT_NAME] = SanskritValue.Shabda(failure.message.orEmpty())
    }

    private var caught: Throwable? = null

    /** अन्यथा रिक्तत्वात्: a failure of another cause is not this handler's; it is thrown on, with दोष restored. */
    fun requireFaultCause(cause: String) {
        val failure = caught ?: return
        val diagnostic = generateSequence(failure) { it.cause }.filterIsInstance<CompiledPaniniExecutionException>().firstOrNull()?.diagnostic
        if (!dev.panini.execution.FailureCause.matches(cause, diagnostic)) { clearFault(); throw failure }
    }

    /** B has run: दोष is what it was before. */
    fun clearFault() {
        val previous = faultStack.removeLast()
        if (previous == null) values.remove(dev.panini.execution.FAULT_NAME) else values[dev.panini.execution.FAULT_NAME] = previous
    }

    /** A name the program stores into: its value, or a failure when nothing has been put in it yet. */
    fun resolveStoredArgument(name: String): SanskritValue = runtimeValue(name)
        ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, dev.panini.execution.StoredNames.unset(name))

    fun resolveArgument(name: String, fallback: SanskritValue?): SanskritValue = runtimeValue(name)
        ?: fallback
        ?: runCatching {
            val evaluated = dev.panini.sankhya.SankhyaEvaluator().evaluateStems(listOf(name))
            val word = dev.panini.sankhya.SankhyaGenerator().cardinal(evaluated.value).final.surface
            SanskritValue.Sankhya(evaluated.value, word)
        }.getOrNull()
        ?: SanskritValue.of(name)

    fun exitFrame() {
        check(parameterFrames.isNotEmpty()) { "No compiled saṃjñā parameter frame is active." }
        val frame = parameterFrames.removeLast()
        frame.callerState?.let(::endCall)
        frame.savedBindings?.forEach { (name, value) ->
            if (value == null) values.remove(name) else values[name] = value
        }
    }

    fun enterBindingFrame(names: Array<String>, argumentValues: Array<SanskritValue>) {
        enterFrame(names, argumentValues, positionalAliases = false)
        val frame = parameterFrames.removeLast()
        parameterFrames.addLast(frame.copy(savedBindings = names.associateWith { values[it] }))
    }

    private class ProcedureCallbackTarget(val owner: Class<*>, val methodName: String,
        val parameterNames: Array<String>)
    private val procedureCallbacks = LinkedHashMap<String, ProcedureCallbackTarget>()

    /** लघु + टा प्रति + वि + भजँ: procedure [name] becomes an operation collection actions may call back. */
    fun registerProcedureCallback(name: String, owner: Class<*>, methodName: String, parameterNames: Array<String>) {
        procedureCallbacks[name] = ProcedureCallbackTarget(owner, methodName, parameterNames)
    }

    /** The Dhātupāṭha's operations, then the program's procedures under their own names. */
    private val callbackCatalog: dev.panini.execution.OperationCatalog by lazy {
        val dhatus = dev.panini.execution.OperationCatalog.default
        dev.panini.execution.OperationCatalog(
            operationsForUpadesha = { name ->
                dhatus.resolveAll(name).ifEmpty {
                    listOfNotNull(procedureCallbacks[name]?.let { target ->
                        dev.panini.execution.DhatuOperation(
                            signature = dev.panini.execution.OperationSignature(listOf(
                                dev.panini.execution.KarakaRequirement(Karaka.KARMAN,
                                    maximumMembers = target.parameterNames.size.coerceAtLeast(1)))),
                            action = CompiledProcedureCallback(name, target),
                        )
                    })
                }
            },
            dhatus = { dhatus.entries.map { it.dhatu }.distinct() },
        )
    }

    /** Calls a compiled procedure as an ordinary call: the visited member, or a fold's accumulator and member. */
    private inner class CompiledProcedureCallback(name: String, private val target: ProcedureCallbackTarget) :
        dev.panini.execution.DhatuAction(name, "प्रक्रिया $name") {
        override fun execute(context: dev.panini.execution.ExecutionContext,
            operation: dev.panini.execution.DhatuOperation): dev.panini.execution.ExecutionResult {
            val members = context.bindings[Karaka.KARMAN]?.let(context::resolveValues).orEmpty()
            val arity = target.parameterNames.size.coerceAtLeast(1)
            if (members.size != arity || target.parameterNames.isEmpty()) return dev.panini.execution.ExecutionResult.Failure(
                ExecutionError.INVALID_VALUE,
                "प्रक्रिया $name declares $arity parameter(s) but the action passes ${members.size}.")
            enterFrame(target.parameterNames, members.toTypedArray())
            return try {
                target.owner.getMethod(target.methodName, CompiledProgramRuntime::class.java).invoke(null, this@CompiledProgramRuntime)
                val result = loadValue("LastResult")
                dev.panini.execution.ExecutionResult.Success(result.toDisplayText(), name, typedValue = result)
            } catch (failure: java.lang.reflect.InvocationTargetException) {
                val cause = failure.targetException as? CompiledPaniniExecutionException ?: throw failure.targetException
                dev.panini.execution.ExecutionResult.Failure(cause.error, cause.message, diagnostic = cause.diagnostic)
            } finally {
                exitFrame()
            }
        }
    }

    fun executeDirectValue(
        dhatuUpadesha: String,
        operationName: String,
        requiredSanadi: String,
        bindings: Map<Karaka, ExecutionExpression>,
        nominalBindings: Map<dev.panini.execution.NominalOperandRole, ExecutionExpression>,
        copularPredicate: dev.panini.execution.CopularPredicate?,
    ): SanskritValue {
        val conversion = dev.panini.execution.DenominativeConversion.operation(dhatuUpadesha, operationName) != null
        val runtimeBindings = bindings.mapValues { (_, expression) ->
            (if (conversion) expression.declaredValue() else expression).resolveCompiledReferences()
        }
        val value = PaniniRuntime.execute(
            dhatuUpadesha,
            operationName,
            requiredSanadi,
            runtimeBindings,
            values,
            nominalBindings.mapValues { (_, expression) -> expression.resolveCompiledReferences() },
            copularPredicate,
            operationCatalog = if (procedureCallbacks.isEmpty()) dev.panini.execution.OperationCatalog.default
                else callbackCatalog,
        )
        return value
    }

    private fun ExecutionExpression.resolveCompiledReferences(): ExecutionExpression = when (this) {
        is ExecutionExpression.Pada -> if (dev.panini.shiksha.Samjna.REFERENCE !in samjnas) this
            else runtimeValue("LastResult")?.let { resolved -> copy(samjnas = resolved.samjnas, value = resolved) } ?: this
        is ExecutionExpression.Coordination -> copy(
            members = members.map { it.resolveCompiledReferences() },
        )
        // A name with no stored value is the word itself, as the interpreter's binder reads it.
        is ExecutionExpression.Reference -> runtimeValue(name)?.let { resolved ->
            ExecutionExpression.Pada(name, resolved.samjnas, resolved)
        } ?: if (name.startsWith("__") || name == "LastResult") this else ExecutionExpression.Pada(name, emptySet(), null)
        is ExecutionExpression.TypedOperand -> referenceName?.let(::runtimeValue)?.let { copy(value = it) } ?: this
        is ExecutionExpression.Superlative -> copy(group = group.resolveCompiledReferences())
    }

    /** What a conversion (§4.2) converts: a word that names a stored value, such as a declared सीमा, is that value, as the interpreter reads it. */
    private fun ExecutionExpression.declaredValue(): ExecutionExpression =
        if (this !is ExecutionExpression.Pada || dev.panini.shiksha.Samjna.REFERENCE in samjnas || memberSelection != null ||
            value != null && (value as? SanskritValue.Shabda)?.text != prakriti) this
        else runtimeValue(prakriti)?.let { stored -> ExecutionExpression.Pada(prakriti, stored.samjnas, stored) } ?: this

    private fun runtimeValue(name: String): SanskritValue? =
        parameterFrames.reversed().firstNotNullOfOrNull { it.parameterValues[name] }
            ?: values[name]

    fun executeParticipantGroup(group: SanskritValue, dhatuUpadesha: String, upasargas: String,
        sanadi: String, avyayas: String, lakara: String, selectedOperation: String,
        otherBindings: Map<Karaka, ExecutionExpression> = emptyMap(),
        historyParticipants: List<dev.panini.execution.HistoryParticipant> = emptyList()): SanskritValue {
        require(otherBindings.keys.none { it == Karaka.KARMAN || it == Karaka.ANIRDHARITA }) {
            "Participant-group auxiliary bindings must not replace its object group."
        }
        val participants = CompilerValueOperations.expandParticipant(group, true)
        val expressions = participants.map { ExecutionExpression.Pada(it.toDisplayText(), it.samjnas, it) }
        if (expressions.isEmpty()) throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
            "A remembered object group requires participants.")
        val expression = if (expressions.size == 1) expressions.single() else ExecutionExpression.Coordination(expressions)
        fun tokens(text: String) = text.split(',').filter { it.isNotEmpty() }.toSet()
        val dhatu = dev.panini.dhatupatha.DhatuPatha.all.singleOrNull { it.upadesha == dhatuUpadesha }
            ?: throw CompiledPaniniExecutionException(ExecutionError.DHATU_NOT_EXECUTABLE, "Unknown canonical dhātu: $dhatuUpadesha")
        val invocation = dev.panini.execution.DhatuInvocation("compiled_participant_group", dhatu,
            otherBindings.mapValues { it.value.resolveCompiledReferences() } + (Karaka.KARMAN to expression),
            selectedOperation.takeIf { it.isNotEmpty() },
            grammaticalFeatures = dev.panini.execution.GrammaticalFeatures(tokens(upasargas), tokens(sanadi),
                tokens(avyayas), lakara.takeIf { it.isNotEmpty() }?.let(dev.panini.core.Lakara::valueOf)),
            historyParticipants = historyParticipants.map { it.copy(expression = it.expression.resolveCompiledReferences()) })
        val resolved = when (val resolution = dev.panini.execution.OperationResolver.resolve(invocation, emptyMap())) {
            is dev.panini.execution.OperationResolution.Resolved -> resolution.value
            is dev.panini.execution.OperationResolution.Invalid -> throw CompiledPaniniExecutionException(resolution.error,
                resolution.message, diagnostic = dev.panini.execution.ExecutionDiagnostic(resolution.code, resolution.message))
            is dev.panini.execution.OperationResolution.MissingInput -> throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, resolution.message)
            is dev.panini.execution.OperationResolution.Ambiguous -> throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
                "Ambiguous participant-group operation: ${resolution.operations}")
        }
        if (resolved.operation.name !in participantGroupOperations) throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE, "Unsupported dynamic participant-group operation: ${resolved.operation.name}")
        val capturedParticipants = resolved.context.historyParticipantValues()
            .mapValues { (_, values) -> values.map(::historySnapshot) }
        val result = resolved.operation.action.execute(dev.panini.execution.withRangeAsMembersOf(resolved.context, resolved.operation), resolved.operation)
        if (result !is dev.panini.execution.ExecutionResult.Success) {
            throw CompiledPaniniExecutionException.from(result, resolved.operation.name)
        }
        val value = result.typedValue ?: SanskritValue.of(result.value, resolved.operation.resultSamjnas)
        recordActionFrame(dhatuUpadesha, value, capturedParticipants)
        resolved.operation.resultBindingKaraka?.let(otherBindings::get)?.bindingName()?.let { storeValue(it, value) }
        return value
    }

    fun snapshot(): Map<String, SanskritValue> = LinkedHashMap(values)

    private val trials = ArrayDeque<Map<String, SanskritValue>>()

    private val settling = ArrayDeque<Pair<SanskritValue?, Int>>()

    fun beginUntilUnchanged() { settling.addLast(values["LastResult"] to 0) }

    fun endUntilUnchanged() { settling.removeLast() }

    fun isUnchanged(): Boolean {
        val (previous, count) = settling.removeLast()
        val now = values["LastResult"]
        if (now != null && previous != null && now.semanticallyEquals(previous)) { settling.addLast(previous to count); return true }
        if (count + 1 >= dev.panini.execution.UntilUnchanged.BOUND) throw CompiledPaniniExecutionException.from(
            dev.panini.execution.CollectionDiagnostics.failure(dev.panini.execution.UntilUnchanged.unsettled()), "UntilUnchanged")
        settling.addLast(now to count + 1)
        return false
    }

    private val watched = HashMap<String, List<SanskritValue?>>()
    private val keptResults = ArrayDeque<SanskritValue?>()

    private fun now(names: String) = names.split(' ').map(::runtimeValue)

    /** चरट्, कुतः: keeps what [names], parted by spaces, were and what changed them. */
    fun noteChanges(names: String, sentence: String, begins: Boolean, inside: Boolean) = dev.panini.execution.FormerValue.note(
        dev.panini.vyakaranam.ast.ChangeNote(sentence, begins, inside), names.split(' '), ::runtimeValue) { name, value ->
            if (value == null) values.remove(name) else values[name] = value }

    fun asked(value: SanskritValue, what: String): SanskritValue = when (val answer = dev.panini.execution.AskedValue.answer(what, value)) {
        is dev.panini.execution.ExecutionResult.Success -> requireNotNull(answer.typedValue)
        else -> throw CompiledPaniniExecutionException.from(answer, what)
    }

    /** यदा यदा: [names], parted by spaces, are what rule [id] watches. */
    fun noteWatched(id: String, names: String) { watched[id] = now(names) }

    fun isWatchedChanged(id: String, names: String): Boolean =
        dev.panini.execution.Whenever.changed(watched[id].orEmpty(), now(names)).also { noteWatched(id, names) }

    fun beginWatched() { keptResults.addLast(values["LastResult"]) }

    /** What the rule's own action changed does not start it again. */
    fun endWatched(id: String, names: String) {
        val kept = keptResults.removeLast()
        if (kept == null) values.remove("LastResult") else values["LastResult"] = kept
        noteWatched(id, names)
    }

    fun beginTrial() { trials.addLast(LinkedHashMap(values)) }

    /** लृङ्: the state is what it was before the trial; only the trial's result stays. */
    fun endTrial() {
        val result = values["LastResult"]
        values.clear()
        values.putAll(trials.removeLast())
        if (result != null) values["LastResult"] = result
    }

    /** A trial that fails leaves the state as it was before it, as in the interpreter. */
    fun abortTrial(failure: Throwable): Throwable {
        val before = trials.removeLast()
        values.clear()
        values.putAll(before)
        return failure
    }

    internal fun resolveValue(name: String): SanskritValue? = runtimeValue(name)

    /** [dhatuUpadesha] is a canonical lexical identity supplied by the compiler. */
    fun recordActionResult(dhatuUpadesha: String, value: SanskritValue) {
        recordActionFrame(dhatuUpadesha, value, emptyMap())
    }

    /** Index the same atomic event under its exact morphology, without duplicating root history. */
    fun indexActionIdentity(dhatuUpadesha: String, identityKey: String) {
        require(identityKey.startsWith("@action:")) { "Invalid structural action history key." }
        val event = requireNotNull(actionResults[dhatuUpadesha]?.lastOrNull()) { "No successful action to index." }
        actionResults.getOrPut(identityKey, ::mutableListOf).add(event)
    }

    /** Records one successful action atomically, keeping result and participants aligned. */
    fun recordActionFrame(
        dhatuUpadesha: String,
        value: SanskritValue,
        participants: Map<dev.panini.core.Karaka, List<SanskritValue>>,
    ) {
        require(dhatuUpadesha.isNotBlank()) { "An action result requires a canonical dhatu identity." }
        require(dev.panini.core.Karaka.ANIRDHARITA !in participants) { "Action participants require resolved kāraka relations." }
        val snapshot = participants.mapValues { (_, members) -> members.map(::historySnapshot) }
        val completed = CompletedAction(historySnapshot(value), snapshot)
        actionResults.getOrPut(dhatuUpadesha, ::mutableListOf).add(completed)
        actionResults.getOrPut(ANY_ACTION_RESULT, ::mutableListOf).add(completed)
    }

    /**
     * A past-tense statement: the latest action under [key] (its exact identity, or its root) whose participants agree
     * with every stated role. Nothing is recorded; a recall is not a new action.
     */
    fun recallActionValues(key: String, roles: Array<Karaka>, participants: Array<SanskritValue>): SanskritValue {
        require(roles.size == participants.size) { "Participant values and roles must align." }
        val stated = roles.indices.groupBy { roles[it] }.mapValues { (_, indices) -> indices.map { historySnapshot(participants[it]) } }
        // A participant group records a named list by its value (क्रमे निक्षिप: the list क्रम), so a stated name is read as
        // the value stored under it, as the interpreter reads it.
        fun stored(value: SanskritValue) = (value as? SanskritValue.Shabda)?.let { runCatching { runtimeValue(it.text) }.getOrNull() }?.let(::historySnapshot)
        fun same(a: List<SanskritValue>?, b: List<SanskritValue>) = a != null && a.size == b.size && a.indices.all { a[it] == b[it] || stored(b[it]) == a[it] }
        return actionResults[key]?.lastOrNull { action -> stated.all { (role, values) -> same(action.participants[role], values) } }?.result
            ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
                "एषा क्रिया पूर्वं न कृता। (No completed action with these participants is remembered; a past-tense statement only recalls (use लोट् to perform it))")
    }

    /** JVM entry point for atomically recording ordered typed participants. */
    fun recordActionFrameValues(
        dhatuUpadesha: String, result: SanskritValue,
        roles: Array<dev.panini.core.Karaka>, participants: Array<SanskritValue>,
    ) {
        require(roles.size == participants.size) { "Participant values and roles must align." }
        val bindings = roles.indices.groupBy { roles[it] }.mapValues { (_, indices) -> indices.map { participants[it] } }
        recordActionFrame(dhatuUpadesha, result, bindings)
    }

    /** Expand only explicit grammatical wrappers, preserving collection-valued participants. */
    fun recordExpandedActionFrameValues(
        dhatuUpadesha: String, result: SanskritValue,
        roles: Array<Karaka>, participants: Array<SanskritValue>, groups: String,
    ) {
        require(roles.size == participants.size && groups.length == participants.size &&
            groups.all { it == '0' || it == '1' }) { "Invalid participant expansion flags." }
        val bindings = linkedMapOf<Karaka, MutableList<SanskritValue>>()
        participants.forEachIndexed { index, value ->
            bindings.getOrPut(roles[index], ::mutableListOf)
                .addAll(CompilerValueOperations.expandParticipant(value, groups[index] == '1'))
        }
        recordActionFrame(dhatuUpadesha, result, bindings)
    }

    /** One-based recency within this dhatu's successful results, across call frames. */
    fun loadActionResult(dhatuUpadesha: String, occurrenceFromLatest: Int): SanskritValue {
        require(occurrenceFromLatest > 0) { "Action-result recency must be one-based." }
        val history = actionResults[dhatuUpadesha]
        return history?.getOrNull(history.size - occurrenceFromLatest)?.result?.let(::historySnapshot)
            ?: throw CompiledPaniniExecutionException(
                ExecutionError.INVALID_VALUE,
                "No completed result $occurrenceFromLatest is available for dhatu '$dhatuUpadesha'.",
            )
    }

    fun loadOrdinalActionResult(dhatuUpadesha: String, ordinalFromOldest: Long): SanskritValue {
        require(ordinalFromOldest > 0) { "Action-result ordinal must be one-based." }
        val history = actionResults[dhatuUpadesha]
        return history?.takeIf { ordinalFromOldest <= it.size.toLong() }?.get((ordinalFromOldest - 1).toInt())?.result?.let(::historySnapshot)
            ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
                "No completed result at ordinal $ordinalFromOldest is available for dhatu '$dhatuUpadesha'.")
    }

    fun loadOrdinalActionParticipants(
        dhatuUpadesha: String, ordinalFromOldest: Long, karaka: dev.panini.core.Karaka,
    ): List<SanskritValue> {
        require(ordinalFromOldest > 0) { "Action-participant ordinal must be one-based." }
        val history = actionResults[dhatuUpadesha]
        val action = history?.takeIf { ordinalFromOldest <= it.size.toLong() }
            ?.get((ordinalFromOldest - 1).toInt())
        return actionParticipants(action, dhatuUpadesha, karaka)
    }

    fun loadActionParticipants(
        dhatuUpadesha: String, occurrenceFromLatest: Int, karaka: dev.panini.core.Karaka,
    ): List<SanskritValue> {
        require(occurrenceFromLatest > 0) { "Action-participant recency must be one-based." }
        val history = actionResults[dhatuUpadesha]
        return actionParticipants(history?.getOrNull(history.size - occurrenceFromLatest), dhatuUpadesha, karaka)
    }

    private fun actionParticipants(
        action: CompletedAction?, dhatuUpadesha: String, karaka: dev.panini.core.Karaka,
    ): List<SanskritValue> = action?.participants?.get(karaka)?.takeIf { it.isNotEmpty() }?.map(::historySnapshot)
        ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
            "No ${karaka.sanskritName} participants are available for the selected action '$dhatuUpadesha'.")

    fun loadActionParticipantValue(dhatuUpadesha: String, recency: Int, karaka: dev.panini.core.Karaka): SanskritValue =
        participantValue(loadActionParticipants(dhatuUpadesha, recency, karaka))

    fun loadOrdinalActionParticipantValue(dhatuUpadesha: String, ordinal: Long, karaka: dev.panini.core.Karaka): SanskritValue =
        participantValue(loadOrdinalActionParticipants(dhatuUpadesha, ordinal, karaka))

    private fun participantValue(members: List<SanskritValue>): SanskritValue =
        if (members.size == 1) members.single() else SanskritValue.Gana(members)

    fun loadActionParticipantGroup(dhatuUpadesha: String, recency: Int, karaka: dev.panini.core.Karaka): SanskritValue =
        SanskritValue.Gana(loadActionParticipants(dhatuUpadesha, recency, karaka))

    fun loadOrdinalActionParticipantGroup(dhatuUpadesha: String, ordinal: Long, karaka: dev.panini.core.Karaka): SanskritValue =
        SanskritValue.Gana(loadOrdinalActionParticipants(dhatuUpadesha, ordinal, karaka))

    fun historySnapshot(value: SanskritValue): SanskritValue {
        val active = java.util.Collections.newSetFromMap(java.util.IdentityHashMap<SanskritValue, Boolean>())
        fun copy(current: SanskritValue): SanskritValue {
            if (!active.add(current)) throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
                "A cyclic structured value cannot be recorded in action history.")
            return try {
                when (current) {
                    is SanskritValue.Gana -> SanskritValue.Gana(current.elements.map(::copy))
                    is SanskritValue.Suchi -> current.copy(items = current.items.map(::copy))
                    is SanskritValue.Rupa -> SanskritValue.Rupa(current.schema, current.fields.mapValues { copy(it.value) })
                    is SanskritValue.Shabda -> current.copy(samjnas = current.samjnas.toSet())
                    else -> current
                }
            } finally { active.remove(current) }
        }
        return copy(value)
    }

    // The bare noun कोश is an empty kośa wherever the lowering loads it as a name.
    fun loadValue(name: String): SanskritValue = runtimeValue(name)
        ?: dev.panini.execution.Kosha.EMPTY.takeIf { name == dev.panini.execution.Kosha.NAME }
        ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
            "No compiled value is bound to '$name'.")

    fun loadValueOrWord(name: String): SanskritValue = runtimeValue(name) ?: SanskritValue.Shabda(name)

    fun storeValue(name: String, value: SanskritValue) {
        if (name == CONDITION_RESULT) {
            reportedCondition = (value as? SanskritValue.Satya)?.boolean
            return
        }
        if (name != "LastResult") {
            parameterFrames.reversed().firstOrNull { name in it.parameterValues }?.let { frame ->
                frame.aliases.getValue(name).forEach { frame.parameterValues[it] = value }
                return
            }
        }
        values[name] = value
        if (name == "LastResult") resultEpoch = Any()
        if (name == "LastResult" && value is SanskritValue.Satya) {
            reportedCondition = value.boolean
        }
    }

    private data class ParameterFrame(
        val parameterValues: MutableMap<String, SanskritValue>,
        val resultEpoch: Any,
        val savedBindings: Map<String, SanskritValue?>? = null,
        val aliases: Map<String, Set<String>>,
        var returnRequested: Boolean = false,
        /** For a procedure call: what its caller could see, restored when the call returns. */
        val callerState: CallerState? = null,
        /** Made from inside a loop: a तिष्ठ in the call leaves that loop. */
        var calledInLoop: Boolean = false,
    )

    private class CallerState(
        val values: Map<String, SanskritValue>,
        val programNames: Set<String>,
    )
}

class CompiledExecutionLimitExceededException(limit: Long) : IllegalStateException(
    "Compiled condition-controlled execution exhausted its host budget of $limit iterations.",
)
