package dev.panini.compiler

import dev.panini.core.Karaka
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionExpression
import dev.panini.core.SupAffix
import dev.panini.execution.ExecutionResult
import dev.panini.execution.SanskritValue
import dev.panini.shiksha.Samjna
import dev.panini.dhatupatha.DhatuPatha

object PaniniRuntime {
    @JvmStatic
    fun createHistoryParticipant(expression: dev.panini.execution.ExecutionExpression,
        projection: String, names: String, implicit: Boolean): dev.panini.execution.HistoryParticipant =
        dev.panini.execution.HistoryParticipant(expression, dev.panini.core.Karaka.valueOf(projection),
            names.split(',').filter { it.isNotEmpty() }.mapTo(linkedSetOf(), dev.panini.core.Karaka::valueOf),
            implicit = implicit)
    @JvmStatic
    fun purana(value: Long, word: String): SanskritValue = SanskritValue.Purana(value, word)
    @JvmStatic
    fun sankhya(value: Long, word: String): SanskritValue {
        return SanskritValue.Sankhya(value, word)
    }

    @JvmStatic
    fun shabda(text: String): SanskritValue {
        return SanskritValue.of(text)
    }

    @JvmStatic
    fun shabdaWithEncodedSamjnas(text: String, samjnas: Array<String>): SanskritValue = SanskritValue.Shabda(
        text,
        samjnas.mapTo(linkedSetOf()) { encoded ->
            if (encoded.startsWith("RUDHI:")) {
                Samjna.Rudhi(encoded.removePrefix("RUDHI:"))
            } else {
                Samjna.valueOf(encoded)
            }
        },
    )

    @JvmStatic
    fun suchi(items: Array<SanskritValue>): SanskritValue = SanskritValue.Suchi(items.toList())

    @JvmStatic
    fun typedSuchi(items: Array<SanskritValue>, typeName: String): SanskritValue {
        val memberType = dev.panini.execution.ListMemberType.valueOf(typeName)
        if (items.any { !memberType.accepts(it) }) {
            throw CompiledPaniniExecutionException(dev.panini.execution.ExecutionError.INVALID_VALUE,
                "List members must satisfy the declared $memberType type.")
        }
        return SanskritValue.Suchi(items.toList(), memberType)
    }

    @JvmStatic
    fun gana(elements: Array<SanskritValue>): SanskritValue = SanskritValue.Gana(elements.toList())

    @JvmStatic
    fun rupa(schema: String, names: Array<String>, values: Array<SanskritValue>): SanskritValue {
        require(names.size == values.size) { "Structured value field names and values must have equal sizes." }
        return SanskritValue.Rupa(schema, names.indices.associate { names[it] to values[it] })
    }

    @JvmStatic
    fun satya(boolean: Boolean, surface: String?): SanskritValue = SanskritValue.Satya(boolean, surface)

    @JvmStatic
    fun range(minimum: SanskritValue.Sankhya, maximum: SanskritValue.Sankhya): SanskritValue =
        SanskritValue.Range(minimum, maximum)

    @JvmStatic
    fun randomRange(minimum: Long, maximum: Long): SanskritValue {
        require(minimum <= maximum) { "Random range minimum must not exceed its maximum." }
        val value = kotlin.random.Random.nextLong(minimum, maximum + 1L)
        val word = dev.panini.sankhya.SankhyaGenerator().cardinal(value).final.surface
        return SanskritValue.Sankhya(value, word)
    }

    @JvmStatic
    fun randomRangeExcluding(excluded: SanskritValue, minimum: Long, maximum: Long): SanskritValue {
        require(minimum <= maximum) { "Random range minimum must not exceed its maximum." }
        val excludedNumbers = when (excluded) {
            is SanskritValue.Suchi -> excluded.items
            is SanskritValue.Gana -> excluded.elements
            else -> error("Random range exclusion requires a collection.")
        }.mapNotNull { (it as? SanskritValue.Sankhya)?.value }.toHashSet()
        val candidates = (minimum..maximum).filterNot(excludedNumbers::contains)
        require(candidates.isNotEmpty()) { "Random range has no value outside the exclusion collection." }
        val value = candidates.random()
        val word = dev.panini.sankhya.SankhyaGenerator().cardinal(value).final.surface
        return SanskritValue.Sankhya(value, word)
    }

    @JvmStatic
    fun mahaSankhya(digits: String): SanskritValue = SanskritValue.MahaSankhya(java.math.BigInteger(digits))

    @JvmStatic
    fun rational(numerator: String, denominator: String, word: String): SanskritValue =
        SanskritValue.Rational(java.math.BigInteger(numerator), java.math.BigInteger(denominator), word)

    @JvmStatic
    fun lopa(): SanskritValue = SanskritValue.Lopa

    @JvmStatic
    fun createPadaExpression(prakriti: String, value: SanskritValue?): ExecutionExpression.Pada {
        return ExecutionExpression.Pada(prakriti, value?.samjnas ?: emptySet(), value)
    }

    @JvmStatic
    fun createPadaExpression(prakriti: String, value: SanskritValue?, samjnas: Array<String>,
        memberSelection: String?): ExecutionExpression.Pada = ExecutionExpression.Pada(prakriti,
        samjnas.mapTo(linkedSetOf()) { encoded ->
            if (encoded.startsWith("RUDHI:")) Samjna.Rudhi(encoded.removePrefix("RUDHI:")) else Samjna.valueOf(encoded)
        }, value, memberSelection?.let(dev.panini.execution.CollectionMemberSelection::valueOf))

    @JvmStatic
    fun createCoordinationExpression(members: Array<ExecutionExpression>): ExecutionExpression.Coordination {
        return ExecutionExpression.Coordination(members.toList())
    }

    @JvmStatic
    fun createReferenceExpression(name: String): ExecutionExpression.Reference {
        return ExecutionExpression.Reference(name)
    }

    @JvmStatic
    fun createSuperlativeExpression(group: ExecutionExpression, predicate: String, key: String?): ExecutionExpression.Superlative =
        ExecutionExpression.Superlative(group, dev.panini.execution.CopularPredicate.valueOf(predicate), key)

    @JvmStatic
    fun createTypedOperandExpression(
        value: SanskritValue,
        sup: SupAffix,
    ): ExecutionExpression.TypedOperand = ExecutionExpression.TypedOperand(value, sup)

    @JvmStatic
    fun createTypedOperandExpression(value: SanskritValue, sup: SupAffix,
        referenceName: String?): ExecutionExpression.TypedOperand = ExecutionExpression.TypedOperand(value, sup, referenceName)

    @JvmStatic
    fun resolveOperation(
        dhatuUpadesha: String,
        operationName: String,
        requiredSanadi: String,
    ): DhatuOperation {
        dev.panini.dhatupatha.DhatuPathaRegistration.ensureRegistered()
        // A stem with क्यङ् is a root by 3.1.32, not an entry of the Dhātupāṭha (§4.2).
        dev.panini.execution.DenominativeConversion.operation(dhatuUpadesha, operationName)?.let { return it }
        val sanadi = requiredSanadi.split(',').filter(String::isNotEmpty).toSet()
        if (sanadi.isEmpty()) return DhatuPatha.resolveOperation(dhatuUpadesha, operationName)
        return DhatuPatha.all.asSequence()
            .filter { it.upadesha == dhatuUpadesha }
            .flatMap { it.operations.asSequence() }
            .first { it.name == operationName && it.trigger.requiredSanadi == sanadi }
    }

    /**
     * Effects compiled programs may perform: those a default PaniniVM grants. A host that has approved
     * more (NETWORK, SEND_MESSAGE, EXECUTE_PROCESS, DELETE_RESOURCE) widens this before running a program.
     */
    @JvmStatic
    @Volatile
    var grantedEffects: Set<dev.panini.execution.ExecutionEffect> = setOf(
        dev.panini.execution.ExecutionEffect.PURE,
        dev.panini.execution.ExecutionEffect.READ_MEMORY,
        dev.panini.execution.ExecutionEffect.WRITE_MEMORY,
        dev.panini.execution.ExecutionEffect.READ_RESOURCE,
        dev.panini.execution.ExecutionEffect.WRITE_RESOURCE,
    )

    /** Where a compiled program's console output (मुद्रय) goes: standard output unless the caller captures it. */
    private val consoleCapture = ThreadLocal<MutableList<String>?>()

    internal fun emitConsole(text: String) {
        consoleCapture.get()?.add(text) ?: println(text)
    }

    /** Runs [block] on this thread and returns what it printed, in order, instead of writing it to standard output. */
    @JvmStatic
    fun <T> captureConsole(block: () -> T): Pair<T, List<String>> {
        val previous = consoleCapture.get()
        val printed = mutableListOf<String>()
        consoleCapture.set(printed)
        try {
            return block() to printed
        } finally {
            consoleCapture.set(previous)
        }
    }

    /** A sentence no operation fits fails where it stands, so an enclosing अन्यथा takes over, as in the interpreter. */
    @JvmStatic
    fun failAction(message: String): Unit = throw CompiledPaniniExecutionException(
        dev.panini.execution.ExecutionError.ACTION_FAILED, message)

    @JvmStatic
    fun failShould(message: String): Unit = throw CompiledPaniniExecutionException.from(
        dev.panini.execution.CollectionDiagnostics.failure(
            dev.panini.execution.ExecutionDiagnostic(dev.panini.execution.ShouldStatement.CODE, message)), "Test")

    /** A procedure's precondition or postcondition that does not hold. */
    @JvmStatic
    fun failContract(code: String, message: String): Unit = throw CompiledPaniniExecutionException.from(
        dev.panini.execution.CollectionDiagnostics.failure(dev.panini.execution.ExecutionDiagnostic(code, message)), "Contract")

    /** ऊनत्वात् न सिध्यति: the program's own failure, with its cause. */
    @JvmStatic
    fun failStated(cause: String): Unit = throw CompiledPaniniExecutionException.from(
        dev.panini.execution.CollectionDiagnostics.failure(dev.panini.execution.FailureCause.stated(cause)), "Statement")

    /** Recursion has no language-level bound; exhausting the host stack is an ordinary failure. */
    @JvmStatic
    fun callStackExhausted(): RuntimeException = CompiledPaniniExecutionException(
        dev.panini.execution.ExecutionError.ACTION_FAILED, "Procedure calls exhausted the host stack.")

    /** The same sandhi, subanta and summary services the interpreter gives its actions. */
    private val linguisticServices by lazy { dev.panini.derivation.LinguisticActionsInitializer.services() }

    /** Answers a host supplies for ग्रह् input on this thread, in order, instead of standard input. */
    private val suppliedInput = ThreadLocal<ArrayDeque<String>?>()
    private val standardInput by lazy { System.`in`.bufferedReader(Charsets.UTF_8) }

    /** Runs [block] with [answers] as the program's input, one per ग्रह्, as a user would type them. */
    @JvmStatic
    fun <T> supplyInput(answers: List<String>, block: () -> T): T {
        val previous = suppliedInput.get()
        suppliedInput.set(ArrayDeque(answers))
        try { return block() } finally { suppliedInput.set(previous) }
    }

    /** ग्रह्: one line of input, from the supplied answers or else from standard input after a prompt. */
    private fun readInput(payload: String): String {
        val request = dev.panini.execution.InputRequest.decode(payload)
            ?: dev.panini.execution.InputRequest(payload, dev.panini.execution.InputValueType.TEXT)
        val supplied = suppliedInput.get()
        if (supplied != null) return supplied.removeFirstOrNull()
            ?: throw inputEnded(request.variableName)
        val hint = when (request.type) {
            dev.panini.execution.InputValueType.TEXT -> ""
            dev.panini.execution.InputValueType.NUMBER -> listOfNotNull(request.minimum, request.maximum)
                .takeIf { it.size == 2 }?.let { " (${it[0]}–${it[1]})" } ?: " (सङ्ख्या)"
            dev.panini.execution.InputValueType.BOOLEAN -> " (सत्यम्/असत्यम्)"
            dev.panini.execution.InputValueType.CHOICE -> " (${request.choices.joinToString("/")})"
        }
        print("${request.variableName}$hint: ")
        System.out.flush()
        return standardInput.readLine()
            ?: throw inputEnded(request.variableName)
    }

    private fun inputEnded(name: String) = CompiledPaniniExecutionException.from(dev.panini.execution.HostDiagnostics.run {
        failure(inputEnded(name), dev.panini.execution.ExecutionError.ACTION_FAILED) }, "Input")

    @JvmStatic
    val defaultDispatcher = dev.panini.execution.external.ExternalCapabilityDispatcher().apply {
        register(dev.panini.execution.ExecutionEffect.READ_RESOURCE) { payload, _ -> readInput(payload) }
        register(dev.panini.execution.ExecutionEffect.NETWORK) { payload, _ ->
            "Simulated dispatch for effect NETWORK with payload '$payload'"
        }
        register(dev.panini.execution.ExecutionEffect.SEND_MESSAGE) { payload, _ ->
            "Simulated dispatch for effect SEND_MESSAGE with payload '$payload'"
        }
        register(dev.panini.execution.ExecutionEffect.EXECUTE_PROCESS) { payload, _ ->
            "Simulated dispatch for effect EXECUTE_PROCESS with payload '$payload'"
        }
    }

    @JvmStatic
    fun execute(
        dhatuUpadesha: String,
        operationName: String,
        requiredSanadi: String,
        bindings: Map<Karaka, ExecutionExpression>,
        variables: Map<String, SanskritValue>,
        nominalBindings: Map<dev.panini.execution.NominalOperandRole, ExecutionExpression>,
        copularPredicate: dev.panini.execution.CopularPredicate?,
        operationCatalog: dev.panini.execution.OperationCatalog = dev.panini.execution.OperationCatalog.default,
    ): SanskritValue {
        dev.panini.sankhya.SankhyaCountingFormRenderer.init()
        val operation = resolveOperation(dhatuUpadesha, operationName, requiredSanadi)
        val action = operation.action
        // The same authority as the interpreter: an effect the host has not granted is not performed.
        val missing = operation.effects - grantedEffects
        if (missing.isNotEmpty()) throw CompiledPaniniExecutionException(dev.panini.execution.ExecutionError.ACTION_FAILED,
            "${operation.name} needs approval for ${missing.joinToString()}.")
        val context = ExecutionContext(
            bindings = bindings,
            variables = variables,
            externalDispatcher = defaultDispatcher,
            nominalBindings = nominalBindings,
            copularPredicate = copularPredicate,
            operationCatalog = operationCatalog,
            linguisticServices = linguisticServices,
        )
        return when (val result = action.execute(dev.panini.execution.withRangeAsMembersOf(context, operation), operation)) {
            is ExecutionResult.Success -> {
                if (result.outputKind == dev.panini.execution.OutputKind.CONSOLE) emitConsole(result.value)
                val value = result.typedValue ?: SanskritValue.of(result.value, operation.resultSamjnas)
                value
            }
            is ExecutionResult.Failure -> {
                throw CompiledPaniniExecutionException.from(result, operation.name)
            }
            else -> throw CompiledPaniniExecutionException.from(result, operation.name)
        }
    }
}
