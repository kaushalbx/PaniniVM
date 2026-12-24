package dev.panini.execution

import dev.panini.analysis.KriyaFrame
import dev.panini.analysis.KriyaId
import dev.panini.execution.binding.VyakaranamExecutionAdapter
import dev.panini.execution.binding.AnalyzedExecutionBinding
import dev.panini.execution.external.ExternalCapabilityDispatcher
import dev.panini.execution.memory.FileKriyaMemoryStore
import dev.panini.execution.memory.KriyaMemory
import dev.panini.execution.memory.RememberedKriya
import dev.panini.execution.memory.withMemoryId
import dev.panini.execution.persistence.StateStore
import dev.panini.execution.sutra.SutraExecutionPipeline
import dev.panini.execution.sutra.SutraPipelineContinuation
import dev.panini.vyakaranam.ast.Ukti
import dev.panini.core.Karaka
import java.util.concurrent.ConcurrentHashMap

/** Owns conversational session state, continuation lifecycle, and kriyā memory. */
internal class SessionRuntime(
    private val store: StateStore,
    private val kriyaMemoryStore: FileKriyaMemoryStore,
    private val externalDispatcher: ExternalCapabilityDispatcher,
) {
    private val sessions = ConcurrentHashMap<String, SambhashanaContext>()
    private val parser = dev.panini.vyakaranam.parser.PaniniParser()
    // Retain lexical cells, never capabilities, across an in-memory suspension.
    private data class SuspendedLocals(val bindings: ProcedureLocalBindings, val sessionKey: String?)
    private val suspendedLocals = WeakIdentityMap<Any, SuspendedLocals>()
    private val kriyaMemories = ConcurrentHashMap<String, KriyaMemory>()
    private val consumedContinuations = WeakIdentityMap<Any, Unit>()

    private fun consumeContinuation(continuation: Any): Boolean =
        consumedContinuations.putIfAbsent(continuation, Unit) == null

    fun kriyaMemory(sessionKey: String): KriyaMemory = kriyaMemories.computeIfAbsent(sessionKey) {
        kriyaMemoryStore.load(sessionKey) { source ->
            VyakaranamExecutionAdapter.analyzeForMemory(source)?.frames.orEmpty()
        } ?: KriyaMemory()
    }

    fun eval(
        utterance: String,
        sessionKey: String?,
        scope: ExecutionScope,
        speaker: String,
        listener: String,
        evaluateCondition: Boolean = false,
        persistSession: Boolean = true,
    ): ExecutionResult {
        if (utterance.isBlank()) return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
            "वाक्यं रिक्तम् अस्ति। (The Sanskrit utterance is empty)")
        val parsed = try { parser.parse(utterance).also { parser.requireWrittenVerbs(it, utterance) } }
        catch (failure: dev.panini.vyakaranam.parser.PaniniParseException) {
            val message = failure.message ?: "वाक्यं न अवगतम्। (The sentence could not be read)"
            val span = failure.errors.firstOrNull()?.span
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, message, diagnostic = ExecutionDiagnostic(
                code = SYNTAX_ERROR,
                message = message,
                span = span,
                offendingText = span?.let { utterance.substring(it.start, it.endExclusive) }.orEmpty(),
            ))
        }
        return eval(parsed.copy(sourceText = utterance), sessionKey, scope, speaker, listener, evaluateCondition,
            persistSession = persistSession)
    }

    /** Executes a canonical AST directly, without a render-and-reparse cycle. */
    fun eval(
        ukti: Ukti,
        sessionKey: String?,
        scope: ExecutionScope,
        speaker: String,
        listener: String,
        evaluateCondition: Boolean = false,
        injectedBindings: Map<Karaka, ExecutionExpression> = emptyMap(),
        persistSession: Boolean = true,
    ): ExecutionResult {
        val bound = when (val analysis = LocalAnaphorBinding.analyzeLinear(ukti.body, scope,
            scope.prakriyaRegistry?.all()?.mapTo(mutableSetOf()) { operation -> operation.nameStem }.orEmpty())) {
            is LocalAnaphorBinding.Analysis.Resolved -> analysis.value
            is LocalAnaphorBinding.Analysis.Invalid -> return ExecutionResult.Failure(
                ExecutionError.INVALID_VALUE,
                with(LocalAnaphorBinding) { analysis.diagnostic.render() },
                diagnostic = with(LocalAnaphorBinding) { analysis.diagnostic.executionDiagnostic() },
            )
        }
        val projected = ukti.copy(body = bound.program)
        return evaluate(
            ukti.sourceText.ifBlank { ukti.body.sourceText },
            sessionKey, bound.scope, speaker, listener, evaluateCondition, persistSession,
        ) { input, context, memory, environment ->
            VyakaranamExecutionAdapter.bindWithAnalysis(
                input, projected, context, memory, environment, injectedBindings,
            )
        }
    }

    private fun evaluate(
        text: String,
        sessionKey: String?,
        scope: ExecutionScope,
        speaker: String,
        listener: String,
        evaluateCondition: Boolean,
        persistSession: Boolean,
        bind: (
            SanskritUktiInput,
            SambhashanaContext,
            KriyaMemory,
            ValueEnvironment,
        ) -> AnalyzedExecutionBinding,
    ): ExecutionResult {
        val activeContext = if (sessionKey != null) {
            sessions.getOrPut(sessionKey) {
                (if (persistSession) store.load(sessionKey) else null)
                    ?: SambhashanaContext(speaker = speaker, listener = listener)
            }
        } else {
            SambhashanaContext(speaker = speaker, listener = listener)
        }
        val input = SanskritUktiInput(
            text = text,
            speaker = activeContext.speaker,
            listener = activeContext.listener,
        )
        val effectiveScope = effectiveScope(scope)
        val memory = sessionKey?.let {
            if (persistSession) kriyaMemory(it) else kriyaMemories.computeIfAbsent(it) { KriyaMemory() }
        } ?: KriyaMemory()
        val analyzedBinding = bind(input, activeContext, memory, effectiveScope.environment)
        val turn = executeBinding(
            analyzedBinding.binding, activeContext, effectiveScope, memory, evaluateCondition,
        )
        val phala = turn.response.phala
        if (phala is Phala.Siddha) {
            val publishedContext = publishBindings(turn.context, activeContext, phala, effectiveScope, evaluateCondition)
            if (sessionKey != null) recordSuccessfulTurn(sessionKey, publishedContext, persistSession)
            // A recalled past action is already in memory; recalling it is not a new action.
            analyzedBinding.analysis?.takeIf { phala.metadata[RECALL_METADATA] == null }?.let {
                if (sessionKey != null) rememberKriyas(sessionKey, turn.context.turnNumber, it.frames, phala, persistSession)
            }
        }
        val result = retainSuspendedLocals(phala.toExecutionResult("panini.eval"), effectiveScope, sessionKey)
        return settle(result, sessionKey, scope, evaluateCondition, persistSession, analyzedBinding.analysis?.frames)
    }

    /** Asks the host about a suspended action until it completes or is refused ([ExecutionScope.requestAuthority]). */
    private fun settle(suspended: ExecutionResult, sessionKey: String?, scope: ExecutionScope, evaluateCondition: Boolean,
        persistSession: Boolean, frames: List<KriyaFrame>?): ExecutionResult {
        val ask = scope.requestAuthority ?: return suspended
        var result = suspended
        var granted = scope
        while (result.completion == Completion.SUSPENDED) {
            val (id, continuation) = when (val current = result) {
                is ExecutionResult.NeedsApproval -> current.invocationId to current.continuation
                is ExecutionResult.NeedsAcceptance -> current.invocationId to current.continuation
                else -> return current
            }
            val answer = ask(result) ?: return ExecutionResult.Failure(ExecutionError.ACTION_FAILED,
                "अनुमतिः न दत्ता। (Execution denied by user for $id.)", result.trace)
            granted = granted.copy(capabilities = granted.capabilities + answer.capabilities,
                acceptedInvocations = granted.acceptedInvocations + answer.acceptedInvocations,
                authorizedSpeakers = granted.authorizedSpeakers + answer.authorizedSpeakers)
            result = resume(continuation, sessionKey, granted, evaluateCondition, persistSession, frames)
        }
        return result
    }

    fun resume(continuation: Any, sessionKey: String?, scope: ExecutionScope, evaluateCondition: Boolean = false,
        persistSession: Boolean = true, frames: List<KriyaFrame>? = null): ExecutionResult {
        val typedContinuation = continuation as? SutraPipelineContinuation
            ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "Invalid continuation object provided.")
        val owner = suspendedLocals[typedContinuation]
        if (owner != null && owner.sessionKey != sessionKey) return ExecutionResult.Failure(
            ExecutionError.INVALID_VALUE, "A suspended lexical frame belongs to a different session.")
        if (!consumeContinuation(typedContinuation)) {
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "Continuation has already been resumed.")
        }

        val lexical = suspendedLocals.remove(typedContinuation)?.bindings
        val resumedScope = effectiveScope(if (lexical == null) scope else scope.copy(
            procedureBindings = lexical,
            environment = scope.environment.mergedWith(ValueEnvironment.live(lexical.values))))
        val turn = SutraExecutionPipeline.resumeTurn(typedContinuation, resumedScope)
        val phala = turn.response.phala
        if (phala is Phala.Siddha) {
            val publishedContext = publishBindings(turn.context, typedContinuation.conversation, phala, resumedScope, evaluateCondition)
            if (sessionKey != null) {
                recordSuccessfulTurn(sessionKey, publishedContext, persistSession)
                (frames ?: VyakaranamExecutionAdapter.analyzeForMemory(typedContinuation.input.text)?.frames)?.let { kriyas ->
                    rememberKriyas(sessionKey, turn.context.turnNumber, kriyas, phala, persistSession)
                }
            }
        }
        return retainSuspendedLocals(phala.toExecutionResult("panini.resume"), resumedScope, sessionKey)
    }

    private fun retainSuspendedLocals(result: ExecutionResult, scope: ExecutionScope, sessionKey: String?): ExecutionResult {
        val continuation = when (result) {
            is ExecutionResult.NeedsApproval -> result.continuation
            is ExecutionResult.NeedsAcceptance -> result.continuation
            else -> null
        }
        if (continuation != null && scope.procedureBindings != null)
            suspendedLocals[continuation] = SuspendedLocals(scope.procedureBindings, sessionKey)
        return result
    }

    private fun publishBindings(current: SambhashanaContext, previous: SambhashanaContext,
        phala: Phala.Siddha, scope: ExecutionScope, isCondition: Boolean = false): SambhashanaContext {
        // A condition is judged, not performed: फल stays the result of the action before it.
        val latest = phala.takeUnless { isCondition }?.values?.entries?.lastOrNull()?.let { (id, display) ->
            phala.typedValues[id] ?: SanskritValue.Shabda(display)
        }
        val key = dev.panini.execution.binding.PhalaReference.RUNTIME_KEY
        val published = latest?.let { current.copy(
            previousResults = current.previousResults + (key to it.toDisplayText()),
            previousTypedResults = current.previousTypedResults + (key to it),
            previousResultSamjnas = current.previousResultSamjnas + (key to it.samjnas),
        ) } ?: current
        val locals = scope.procedureBindings ?: return published
        locals.accept(phala.localBindings)
        fun <V> restore(values: Map<String, V>, old: Map<String, V>): Map<String, V> =
            (values - locals.names) + old.filterKeys { it in locals.names }
        return published.copy(
            previousResults = restore(published.previousResults, previous.previousResults),
            previousTypedResults = restore(published.previousTypedResults, previous.previousTypedResults),
            previousResultSamjnas = restore(published.previousResultSamjnas, previous.previousResultSamjnas),
        )
    }

    private fun executeBinding(
        binding: ExecutionBindingResult,
        context: SambhashanaContext,
        scope: ExecutionScope,
        memory: KriyaMemory,
        evaluateCondition: Boolean,
    ): SambhashanaTurn = when (binding) {
        is ExecutionBindingResult.Bound -> SutraExecutionPipeline.executeTurn(
            binding.ukti, binding.trace, context, scope, memory, evaluateCondition,
        )
        is ExecutionBindingResult.NeedsInput -> SambhashanaTurn(
            SanskritPrativacanaRenderer.render(
                Phala.Asiddha(ExecutionResult.NeedsInput(emptySet(), binding.message), emptyList()),
            ),
            context,
        )
        is ExecutionBindingResult.Invalid -> SambhashanaTurn(
            SanskritPrativacanaRenderer.render(
                Phala.Asiddha(
                    ExecutionResult.Failure(ExecutionError.INVALID_VALUE, binding.message,
                        diagnostic = binding.diagnostic),
                    emptyList(),
                ),
            ),
            context,
        )
    }

    fun load(sessionKey: String): SambhashanaContext? = store.load(sessionKey)?.also {
        sessions[sessionKey] = it
    }

    fun value(sessionKey: String, name: String): SanskritValue? =
        sessions[sessionKey]?.previousTypedResults?.get(name)

    /** Restore only the lexical member binding; retain body results and other state. */
    fun <T> withRestoredBinding(sessionKey: String, name: String, persistSession: Boolean, body: () -> T): T {
        val before = sessions[sessionKey]
        fun <V> restore(current: Map<String, V>, old: Map<String, V>?): Map<String, V> =
            (current - name) + old.orEmpty().filterKeys { it == name }
        return try { body() } finally {
            sessions[sessionKey]?.let { current ->
                val restored = current.copy(
                    previousResults = restore(current.previousResults, before?.previousResults),
                    previousTypedResults = restore(current.previousTypedResults, before?.previousTypedResults),
                    previousResultSamjnas = restore(current.previousResultSamjnas, before?.previousResultSamjnas),
                )
                if (restored != current) recordSuccessfulTurn(sessionKey, restored, persistSession)
            }
        }
    }

    /** Retains a typed result produced by a structured AST operation outside the action pipeline. */
    /**
     * गुणवतः मूल्यं गृहाण: a sentence completed without the planner (field access) is still an action.
     * Its value becomes the result, and its kriyā is remembered as one turn, so a later ग्रहणस्य फलम्
     * refers to it rather than to an earlier ग्रहण.
     */
    fun retainActionResult(sessionKey: String, ukti: Ukti, value: SanskritValue, speaker: String,
        listener: String, persistSession: Boolean) {
        retainStructuredResult(sessionKey, value, speaker, listener, persistSession)
        val frames = VyakaranamExecutionAdapter.analyzeForMemory(ukti)?.frames
        val frame = frames?.singleOrNull() ?: return
        val context = sessions.getValue(sessionKey)
        // Past every remembered turn too: memory keeps one entry per id, so a reused turn would be dropped.
        val turn = maxOf(context.turnNumber, kriyaMemory(sessionKey).entries.maxOfOrNull { it.turn } ?: 0) + 1
        recordSuccessfulTurn(sessionKey, context.copy(turnNumber = turn), persistSession)
        val memory = kriyaMemory(sessionKey).remember(listOf(RememberedKriya(turn,
            frame.withMemoryId(KriyaId("turn-$turn-kriya-1")), value)))
        kriyaMemories[sessionKey] = memory
        if (persistSession) kriyaMemoryStore.save(sessionKey, memory)
    }

    fun keepValue(sessionKey: String, name: String, value: SanskritValue?, speaker: String, listener: String, persistSession: Boolean) {
        val context = sessions[sessionKey] ?: SambhashanaContext(speaker, listener)
        recordSuccessfulTurn(sessionKey, context.copy(
            previousResults = if (value == null) context.previousResults - name else context.previousResults + (name to value.toDisplayText()),
            previousResultSamjnas = if (value == null) context.previousResultSamjnas - name else context.previousResultSamjnas + (name to value.samjnas),
            previousTypedResults = if (value == null) context.previousTypedResults - name else context.previousTypedResults + (name to value),
        ), persistSession)
    }

    fun retainStructuredResult(sessionKey: String, value: SanskritValue, speaker: String, listener: String,
        persistSession: Boolean) {
        val context = sessions[sessionKey] ?: SambhashanaContext(speaker, listener)
        val values = mapOf(dev.panini.execution.binding.PhalaReference.RUNTIME_KEY to value)
        recordSuccessfulTurn(sessionKey, context.copy(
            previousResults = context.previousResults + values.mapValues { it.value.toDisplayText() },
            previousResultSamjnas = context.previousResultSamjnas + values.mapValues { it.value.samjnas },
            previousTypedResults = context.previousTypedResults + values,
        ), persistSession)
    }

    /**
     * A procedure call's own session: it starts from everything its caller can see, and what it assigns
     * stays in it. Only the call's result returns to the caller ([retainStructuredResult]).
     */
    fun fork(parentKey: String, childKey: String) {
        sessions[parentKey]?.let { sessions[childKey] = it } ?: sessions.remove(childKey)
        kriyaMemories[parentKey]?.let { kriyaMemories[childKey] = it } ?: kriyaMemories.remove(childKey)
    }

    /**
     * Program state ([program]: what the program had before its outermost call) changed by a call is changed
     * for its caller too; values first set within the call stay with it. Result roles (फल) are not copied:
     * the caller receives the call's result separately. Action history is discourse, not a value, so what the
     * call did stays known to its caller.
     */
    fun returnFromCall(childKey: String, parentKey: String, program: Set<String>) {
        kriyaMemories[childKey]?.let { kriyaMemories[parentKey] = it }
        val child = sessions[childKey] ?: return
        // The call's discourse (its turns and the results they produced) continues the caller's, so the
        // caller's next turn is numbered after the call's and is never mistaken for one already remembered.
        val parent = (sessions[parentKey] ?: child.copy(previousResults = emptyMap(),
            previousResultSamjnas = emptyMap(), previousTypedResults = emptyMap()))
            .copy(resultHistory = child.resultHistory, turnNumber = child.turnNumber)
        val resultRoles = setOf(dev.panini.execution.binding.PhalaReference.RUNTIME_KEY,
            dev.panini.execution.binding.PhalaReference.KEY, "पूर्वफल")
        val changed = child.previousTypedResults.filter { (name, value) ->
            name in program && name !in resultRoles && parent.previousTypedResults[name] != value
        }
        sessions[parentKey] = parent.copy(
            previousResults = parent.previousResults + changed.mapValues { it.value.toDisplayText() },
            previousResultSamjnas = parent.previousResultSamjnas + changed.mapValues { it.value.samjnas },
            previousTypedResults = parent.previousTypedResults + changed,
        )
    }

    fun names(sessionKey: String): Set<String> = sessions[sessionKey]?.previousTypedResults?.keys.orEmpty()

    fun discard(sessionKey: String) {
        sessions.remove(sessionKey)
        kriyaMemories.remove(sessionKey)
    }

    fun listKeys(): List<String> = store.listKeys()

    fun checkpoint(sessionKey: String): SessionCheckpoint = SessionCheckpoint(
        context = sessions[sessionKey] ?: store.load(sessionKey),
        kriyaMemory = kriyaMemories[sessionKey] ?: kriyaMemoryStore.load(sessionKey) { source ->
            VyakaranamExecutionAdapter.analyzeForMemory(source)?.frames.orEmpty()
        },
    )

    fun restore(sessionKey: String, checkpoint: SessionCheckpoint) {
        checkpoint.context?.let {
            sessions[sessionKey] = it
            store.save(sessionKey, it)
        } ?: run {
            sessions.remove(sessionKey)
            store.delete(sessionKey)
        }
        checkpoint.kriyaMemory?.let {
            kriyaMemories[sessionKey] = it
            kriyaMemoryStore.save(sessionKey, it)
        } ?: run {
            kriyaMemories.remove(sessionKey)
            kriyaMemoryStore.delete(sessionKey)
        }
    }

    private fun effectiveScope(scope: ExecutionScope): ExecutionScope = scope.copy(
        stateStore = scope.stateStore ?: store,
        externalDispatcher = scope.externalDispatcher ?: externalDispatcher,
    )

    private fun recordSuccessfulTurn(sessionKey: String, context: SambhashanaContext, persistSession: Boolean) {
        sessions[sessionKey] = context
        if (persistSession) store.save(sessionKey, context)
    }

    private fun rememberKriyas(
        sessionKey: String,
        turn: Int,
        frames: List<KriyaFrame>,
        phala: Phala.Siddha,
        persistSession: Boolean = true,
    ) {
        if (frames.isEmpty()) return
        val invocationValues = phala.typedValues.entries
            .mapNotNull { (id, value) -> KriyaInvocationId.indexOf(id)?.let { Triple(it, id, value) } }
            .sortedBy { (index) -> index }
        val remembered = invocationValues.mapIndexed { index, (_, invocationId, value) ->
            RememberedKriya(
                turn = turn,
                frame = frames[index % frames.size].withMemoryId(KriyaId("turn-$turn-kriya-${index + 1}")),
                phala = value,
                participants = phala.participantValues[invocationId].orEmpty(),
            )
        }
        if (remembered.isNotEmpty()) {
            val memory = kriyaMemory(sessionKey).remember(remembered)
            kriyaMemories[sessionKey] = memory
            if (persistSession) kriyaMemoryStore.save(sessionKey, memory)
        }
    }
}

data class SessionCheckpoint(
    val context: SambhashanaContext?,
    val kriyaMemory: KriyaMemory?,
)
