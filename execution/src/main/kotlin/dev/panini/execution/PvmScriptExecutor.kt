package dev.panini.execution

import dev.panini.execution.binding.baseText
import dev.panini.vyakaranam.ast.Conditional
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Pipeline
import dev.panini.vyakaranam.ast.Prakriya
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.Quotation
import dev.panini.vyakaranam.ast.Repeat
import dev.panini.vyakaranam.ast.Recurrence
import dev.panini.vyakaranam.ast.Scope
import dev.panini.vyakaranam.ast.Sequence
import dev.panini.vyakaranam.ast.WhileLoop
import dev.panini.vyakaranam.ast.ForEach
import dev.panini.vyakaranam.ast.CollectionQuantifier
import dev.panini.vyakaranam.ast.CollectionRelativeAction
import dev.panini.vyakaranam.ast.CollectionRelativeCardinality
import dev.panini.vyakaranam.ast.CollectionRelativeDirection
import dev.panini.vyakaranam.ast.QuantifiedCollectionPredicate
import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.ast.Ukti
import dev.panini.vyakaranam.ast.grammaticalInvocations
import dev.panini.vyakaranam.ast.relationSpan
import java.io.File

/** Executes PVM scripts and projects behind the stable [PaniniVM] facade. */
internal class PvmScriptExecutor(private val vm: PaniniVM) {
    private val prakriyaExecutor = PrakriyaExecutor()
    private val structuredValueExecutor = StructuredValueExecutor()
    private val projectLoader = PvmProjectLoader(vm.executionMetrics)
    private val sequenceExecutor = PvmSequenceExecutor()
    private val loopExecutor = PvmLoopExecutor()
    private val invocationExecutor = PvmInvocationExecutor(vm)
    private val conditionalExecutor = PvmConditionalExecutor(vm, structuredValueExecutor)
    /** Execute caller-owned control-flow AST without rendering or reparsing it. */
    fun evalProgram(program: ProgramNode, sessionKey: String?, scope: ExecutionScope,
        speaker: String, listener: String, persistSession: Boolean): List<ExecutionResult> {
        val registry = scope.prakriyaRegistry ?: PrakriyaRegistry()
        return executeProgramNode(program, ExecutionContext(
            sessionKey ?: "ast-${System.identityHashCode(program)}", scope.copy(prakriyaRegistry = registry),
            speaker, listener, registry, null, mutableMapOf(), mutableMapOf(), null, persistSession))
    }

    fun evalScript(
        scriptContent: String,
        sourceFile: String? = null,
        sessionKey: String? = null,
        scope: ExecutionScope,
        speaker: String,
        listener: String,
        prakriyaRegistry: PrakriyaRegistry? = null,
        onResult: ((ExecutionResult) -> Unit)? = null,
        persistSession: Boolean = sessionKey != null,
        parsedStatements: List<PvmScriptStatement>? = null,
    ): List<ExecutionResult> {
        val results = mutableListOf<ExecutionResult>()
        // A program run on its own has no other file to bring a procedure from.
        if (prakriyaRegistry == null) Imports.all(scriptContent).firstOrNull { StandardLibrary.file(it.file) == null }?.let { import ->
            return listOf(HostDiagnostics.failure(Imports.failure(import, "No other file is part of this program.")))
                .also { failures -> failures.forEach { onResult?.invoke(it) } }
        }
        val effectiveSessionKey = sessionKey ?: "script-${System.identityHashCode(scriptContent)}"
        val written = try {
            parsedStatements ?: PvmScript.parse(scriptContent).let { statements ->
                // A compound may name procedures of the project's other files.
                prakriyaRegistry?.all()?.mapTo(mutableSetOf()) { it.nameStem.substringBefore("+").trim() }?.takeIf { it.isNotEmpty() }
                    ?.let { Composition.lower(statements, it) } ?: statements
            }
        } catch (error: RuntimeException) {
            val diagnostic = sourceDiagnostic(error, scriptContent) ?: throw error
            return listOf(HostDiagnostics.failure(diagnostic)).also { failures -> failures.forEach { onResult?.invoke(it) } }
        }
        // What the program brings is set before its own first sentence.
        val parsed = prakriyaRegistry?.brought.orEmpty() + written
        if (sourceFile != null) vm.executionMetrics.recordParsedFile()
        vm.executionMetrics.recordParsedSentences(parsed.sentenceCount())

        val registry = prakriyaRegistry ?: PrakriyaRegistry().also { fresh ->
            // A program run on its own may still bring procedures from the standard library.
            Imports.all(scriptContent).mapNotNull { StandardLibrary.source(it.file)?.let { source -> it to source } }
                .distinctBy { it.first.file }.forEach { (import, source) ->
                    val path = StandardLibrary.PREFIX + import.file
                    projectLoader.registerDeclarations(fresh, PvmScript.parse(source), path, includeExecutionModifiers = false)
                    import.procedures.firstOrNull { fresh.resolve(it)?.sourceFile != path }?.let { missing ->
                        return listOf(HostDiagnostics.failure(Imports.failure(import, "The library file has no procedure $missing.")))
                            .also { failures -> failures.forEach { onResult?.invoke(it) } }
                    }
                }
        }
        try {
            projectLoader.registerDeclarations(registry, parsed, sourceFile)
        } catch (error: PvmSemanticException) {
            return listOf(ExecutionResult.Failure(ExecutionError.INVALID_VALUE, error.diagnostic.message,
                diagnostic = error.diagnostic)).also { failures -> failures.forEach { onResult?.invoke(it) } }
        }

        val effectiveScope = scope.copy(
            prakriyaRegistry = registry,
            storedNames = scope.storedNames + StoredNames.of(scriptContent),
        )
        val structStore = mutableMapOf<String, TaddhitaStruct>()
        val structSchemas = mutableMapOf<String, TaddhitaStructSchema>()
        val sourceMap = SourceTextMap(scriptContent)
        var sourceCursor = 0
        var currentStart = 0
        var currentSentence = ""
        // Listeners see each failure already located in the script, as the returned results do.
        val locatingListener = onResult?.let { listener ->
            { result: ExecutionResult -> listener(locateFailure(result, sourceMap, currentStart, currentSentence)) }
        }
        var context = ExecutionContext(
            effectiveSessionKey, effectiveScope, speaker, listener, registry, sourceFile,
            structStore, structSchemas, locatingListener, persistSession,
        )

        for (item in parsed) {
            if (item is PvmScriptStatement.RangeDefinition) {
                context = context.copy(scope = context.scope.copy(environment =
                    context.scope.environment.with(ACTIVE_RANGE_NAME, item.range)))
                continue
            }
            val statement = item as? PvmScriptStatement.Sentence ?: continue
            val program = statement.program
            val sentenceStart = sourceCursor
            currentStart = sentenceStart
            currentSentence = statement.text
            sourceMap.locate(statement.text, sourceCursor)?.let { sourceCursor = it.nextCompactOffset }
            val resultsBefore = results.size
            try {
                when (val semantics = statement.semantics) {
                is PvmSentenceSemantics.SchemaDeclaration -> {
                    registry.registerSchema(semantics.schema)
                    structSchemas[semantics.schema.nameStem] = semantics.schema
                }
                is PvmSentenceSemantics.StructFieldAssertion -> {
                    val assertion = semantics.assertion
                    val existing = structStore[assertion.ownerStem]
                    structStore[assertion.ownerStem] = TaddhitaStruct(
                        nameStem = assertion.ownerStem,
                        attributes = existing?.attributes.orEmpty() +
                            (assertion.fieldStem to assertion.valueStem),
                        typedAttributes = existing?.typedAttributes.orEmpty() +
                            (assertion.fieldStem to TaddhitaStructEngine.assertionValue(assertion)),
                    )
                    // The possessor names its record as a value, so the kośa forms read it by field (§7.10.2).
                    val record = structStore.getValue(assertion.ownerStem)
                    context = context.copy(scope = context.scope.copy(environment = context.scope.environment.with(
                        assertion.possessorKey, SanskritValue.Rupa(assertion.ownerStem, record.typedAttributes))))
                }
                is PvmSentenceSemantics.AttributePipeline -> executeStructuredPipeline(
                    semantics,
                    context,
                ).also(results::addAll)
                is PvmSentenceSemantics.AttributeAccess -> structuredValueExecutor.resolve(
                    semantics.access, structStore,
                ) { name -> vm.runtimeValue(effectiveSessionKey, name) }.let {
                    if (it is ExecutionResult.Success) it.typedValue?.let { value ->
                        if (program != null) vm.retainActionResult(effectiveSessionKey,
                            dev.panini.vyakaranam.ast.Ukti(statement.text, body = program), value, speaker, listener, persistSession)
                        else vm.retainStructuredResult(effectiveSessionKey, value, speaker, listener, persistSession)
                    }
                    results += it
                    context.publish(it)
                }
                is PvmSentenceSemantics.StructuredConditional ->
                    executeProgramNode(semantics.conditional, context).also(results::addAll)
                PvmSentenceSemantics.Executable -> if (program != null) {
                    executeProgramNode(program, context.copy(statement = program)).also(results::addAll)
                } else {
                    val result = vm.evalScriptUtterance(
                        statement.text,
                        effectiveSessionKey,
                        effectiveScope,
                        speaker,
                        listener,
                        persistSession,
                    )
                    results += result
                    context.publish(result)
                }
                }
            } catch (error: PvmSemanticException) {
                val failure = ExecutionResult.Failure(
                    ExecutionError.INVALID_VALUE,
                    error.diagnostic.message,
                    diagnostic = error.diagnostic,
                )
                results += failure
                context.publish(failure)
            }
            for (index in resultsBefore until results.size) {
                results[index] = locateFailure(results[index], sourceMap, sentenceStart, statement.text)
            }
            val last = results.lastOrNull()
            if (last != null && last.completion in setOf(Completion.HALTED, Completion.FAILED, Completion.SUSPENDED)) break
        }
        return results
    }

    /**
     * A failure whose diagnostic has no span is located in the script: at its offending text within its
     * sentence, else at the whole sentence, so every reported failure points into the source.
     */
    private fun locateFailure(result: ExecutionResult, sourceMap: SourceTextMap, sentenceStart: Int,
        sentence: String): ExecutionResult {
        val failure = result as? ExecutionResult.Failure ?: return result
        val diagnostic = failure.diagnostic ?: return result
        if (diagnostic.span != null) return result
        val located = diagnostic.offendingText.takeIf(String::isNotBlank)?.let { sourceMap.locate(it, sentenceStart) }
            ?: sourceMap.locate(sentence, sentenceStart) ?: return result
        val span = dev.panini.vyakaranam.ast.DocumentSourceSpan(located.span.start, located.span.endExclusive)
        return failure.copy(diagnostic = diagnostic.copy(span = span))
    }

    /** The single recursive execution boundary for every parsed executable node. */
    private fun executeProgramNode(
        node: ProgramNode,
        nodeContext: ExecutionContext,
    ): List<ExecutionResult> {
        vm.executionMetrics.recordAstNode()
        val context = observed(node, withProcedureCallbacks(nodeContext))
        return when (node) {
        is Invocation -> {
            if (NaturalScriptStop.matches(node)) {
                NaturalScriptStop.contextDiagnostic(
                    node,
                    context.scope.procedureBindings?.hasProcedureOwner == true,
                )?.let { diagnostic ->
                    return listOf(ExecutionResult.Failure(
                        ExecutionError.INVALID_VALUE,
                        diagnostic.message,
                        diagnostic = ExecutionDiagnostic.from(diagnostic),
                    )).also(context::publish)
                }
                return listOf(ExecutionResult.Success(
                    value = "विरतम्",
                    operation = "pvm.natural-script-stop",
                    controlSignal = ExecutionControlSignal.HALT_SCRIPT,
                )).also(context::publish)
            }
            NaturalLoopStop.retiredDiagnostic(node)?.let { diagnostic ->
                return listOf(ExecutionResult.Failure(ExecutionError.INVALID_VALUE, diagnostic.message,
                    diagnostic = ExecutionDiagnostic.from(diagnostic))).also(context::publish)
            }
            if (context.loopDepth > 0 && NaturalLoopStop.matches(node)) {
                return listOf(ExecutionResult.Success(
                    // The same value the compiled runtime gives a break (CompiledProgramRuntime.requestBreak).
                    value = "विजयः",
                    operation = "pvm.natural-loop-stop",
                    typedValue = SanskritValue.Shabda("विजयः"),
                    controlSignal = ExecutionControlSignal.BREAK_LOOP,
                )).also(context::publish)
            }
            // A wish (सन् in लट्) is stated, not done: nothing runs and फल stays as it was.
            if (node.intent) return listOf(ExecutionResult.Success(value = "", operation = "pvm.intent")).also(context::publish)
            node.repeatUntilUnchanged?.let { if (!context.conditionEvaluation) return executeUntilUnchanged(node, it, context) }
            if (node.trial && !context.conditionEvaluation) return executeTrial(node, context)
            StatedFailure.cause(node)?.let { cause ->
                return listOf(CollectionDiagnostics.failure(FailureCause.stated(cause))).also(context::publish) }
            if (!context.conditionEvaluation) ShouldStatement.condition(node)?.let { return executeShould(node, it, context) }
            if (!context.conditionEvaluation && context.scope.procedureBindings?.hasProcedureOwner == true) {
                val bound = when (val analysis = LocalAnaphorBinding.analyze(node, context.scope)) {
                    is LocalAnaphorBinding.Analysis.Resolved -> analysis.value
                    is LocalAnaphorBinding.Analysis.Invalid -> return anaphorFailure(analysis.diagnostic, context)
                }
                // फलं सूच्याः योगः अस्ति: a value worked out in the sentence is returned like any other.
                val stated = if (!ProcedureResultStatement.mayState(bound.invocation)) null else try {
                    structuredValueExecutor.resolveInvocation(bound.invocation, context.structStore, context.registry.all().mapTo(mutableSetOf()) { it.nameStem }) { name ->
                        bound.scope.environment.values[name] ?: vm.runtimeValue(context.sessionKey, name) }
                } catch (error: ValuePhraseException) { return listOf(error.failure).also(context::publish) }
                val relation = when (val analysis = ProcedureResultStatement.analyze(
                    stated?.invocation ?: bound.invocation,
                    roleShadowed = bound.scope.procedureBindings?.isDeclaredInProcedure("फल") == true,
                )) {
                    ProcedureResultStatement.Analysis.NotResult -> null
                    is ProcedureResultStatement.Analysis.Resolved -> analysis.relation
                    is ProcedureResultStatement.Analysis.Invalid -> return listOf(ExecutionResult.Failure(
                        ExecutionError.INVALID_VALUE,
                        analysis.diagnostic.message,
                        diagnostic = ExecutionDiagnostic.from(analysis.diagnostic),
                    )).also(context::publish)
                }
                if (relation != null) {
                    val value = try { NominalResultSemantics.operand(relation.value).resolve { name ->
                        stated?.environment?.values?.get(name) ?: bound.scope.environment.values[name] ?: vm.runtimeValue(context.sessionKey, name)
                    } } catch (failure: IllegalArgumentException) {
                        return listOf(failure.toFailure("Invalid procedure result value.")).also(context::publish)
                    }
                    vm.retainStructuredResult(context.sessionKey, value, context.speaker, context.listener, context.persistSession)
                    return listOf(ExecutionResult.Success(value.toDisplayText(), "pvm.procedure-result",
                        typedValue = value, controlSignal = ExecutionControlSignal.RETURN_PROCEDURE)).also(context::publish)
                }
            }
            TaddhitaStructEngine.detectAttributeAccess(node.vakya)?.let { access ->
                val result = structuredValueExecutor.resolve(access, context.structStore) { name ->
                    context.scope.environment.values[name] ?: vm.runtimeValue(context.sessionKey, name)
                }
                if (result is ExecutionResult.Success) result.typedValue?.let { value ->
                    vm.retainActionResult(context.sessionKey, dev.panini.vyakaranam.ast.Ukti(node.sourceText, body = node),
                        value, context.speaker, context.listener, context.persistSession)
                }
                context.publish(result)
                return listOf(result)
            }
            node.implicitValuePada?.let { nominal ->
                val bound = when (val analysis = LocalAnaphorBinding.analyze(node, context.scope)) {
                    is LocalAnaphorBinding.Analysis.Resolved -> analysis.value
                    is LocalAnaphorBinding.Analysis.Invalid -> return anaphorFailure(analysis.diagnostic, context)
                }
                val value = NominalResultSemantics.operand(bound.invocation.implicitValuePada ?: nominal).resolve { name ->
                    bound.scope.environment.values[name] ?: vm.runtimeValue(context.sessionKey, name)
                }
                vm.retainStructuredResult(context.sessionKey, value, context.speaker, context.listener, context.persistSession)
                return listOf(ExecutionResult.Success(value.toDisplayText(), "pvm.nominal-result",
                    typedValue = value, conditionValue = (value as? SanskritValue.Satya)?.boolean)).also(context::publish)
            }
            val listExpansion = when (val analysis = ListDeclarationLowering.analyze(node)) {
                ListDeclarationLowering.Analysis.NotDeclaration -> null
                is ListDeclarationLowering.Analysis.Resolved -> analysis.sequence
                is ListDeclarationLowering.Analysis.Invalid -> return listOf(ExecutionResult.Failure(
                    ExecutionError.INVALID_VALUE,
                    analysis.diagnostic.message,
                    diagnostic = ExecutionDiagnostic.from(analysis.diagnostic),
                )).also(context::publish)
            }
            val ordinalExpansion = when (val analysis = OrdinalObjectLowering.analyze(node)) {
                OrdinalObjectLowering.Analysis.NotOrdinalObject -> null
                is OrdinalObjectLowering.Analysis.Resolved -> analysis.sequence
                is OrdinalObjectLowering.Analysis.Invalid -> return listOf(ExecutionResult.Failure(
                    ExecutionError.INVALID_VALUE,
                    analysis.diagnostic.message,
                    diagnostic = ExecutionDiagnostic.from(analysis.diagnostic),
                )).also(context::publish)
            }
            val priorExpansion = when (val analysis = PriorActionLowering.analyze(node)) {
                PriorActionLowering.Analysis.NotPriorAction -> null
                is PriorActionLowering.Analysis.Resolved -> analysis.sequence
                is PriorActionLowering.Analysis.Invalid -> return listOf(ExecutionResult.Failure(
                    ExecutionError.INVALID_VALUE,
                    analysis.diagnostic.message,
                    diagnostic = ExecutionDiagnostic.from(analysis.diagnostic),
                )).also(context::publish)
            }
            val placements = when (val analysis = PairedPlacement.analyze(node)) {
                PairedPlacement.Analysis.NotPaired -> null
                is PairedPlacement.Analysis.Resolved -> analysis.sequence
                is PairedPlacement.Analysis.Invalid -> return listOf(ExecutionResult.Failure(
                    ExecutionError.INVALID_VALUE,
                    analysis.diagnostic.message,
                    diagnostic = ExecutionDiagnostic.from(analysis.diagnostic),
                )).also(context::publish)
            }
            val expanded = listExpansion ?: ordinalExpansion ?: priorExpansion ?: placements
            expanded?.let { executeSequenceNode(it, context) } ?: executeInvocationNode(node, context)
        }
        is Sequence -> executeSequenceNode(node, context)
        is Conditional -> executeConditionalNode(node, context)
        is Repeat -> buildList {
            repeat(node.count) {
                val produced = executeProgramNode(node.body, context.copy(
                    loopDepth = context.loopDepth + 1,
                    onResult = { context.publish(it.consumeLoopBreak()) },
                ))
                addAll(produced.map(ExecutionResult::consumeLoopBreak))
                if (produced.endsEarly) return@buildList
            }
        }
        is Recurrence -> executeRecurrence(node, context)
        is WhileLoop -> executeWhileLoop(node, context)
        is ForEach -> executeForEach(node, context)
        is CollectionRelativeAction -> executeCollectionRelativeAction(node, context)
        is QuantifiedCollectionPredicate -> executeQuantifiedCollectionPredicate(node, context)
        is dev.panini.vyakaranam.ast.RelativeSelection -> executeRelativeSelection(node, context)
        is Pipeline -> PurvaparaPipelineEngine.executePipeline(
            node, vm, context.sessionKey, context.scope, context.speaker, context.listener,
            context.registry, callerSourceFile = context.sourceFile,
            persistSession = context.persistSession,
        ).also(context::publish)
        is Quotation -> {
            val expanded = when (val analysis = ListDeclarationLowering.analyze(node)) {
                ListDeclarationLowering.Analysis.NotDeclaration -> null
                is ListDeclarationLowering.Analysis.Resolved -> analysis.sequence
                is ListDeclarationLowering.Analysis.Invalid -> return listOf(ExecutionResult.Failure(
                    ExecutionError.INVALID_VALUE,
                    analysis.diagnostic.message,
                    diagnostic = ExecutionDiagnostic.from(analysis.diagnostic),
                )).also(context::publish)
            }
            expanded?.let { executeSequenceNode(it, context) } ?: executeEvaluatorNode(node, context)
        }
        is Prakriya -> executeBody(node.body, context)
        is Scope -> executeBody(node.body, context)
        }
    }

    /** Tells the scope's observer that [node] is about to run. What a sentence is worked out through is not announced again. */
    private fun observed(node: ProgramNode, context: ExecutionContext): ExecutionContext {
        val observer = context.scope.observer ?: return context
        if (context.conditionEvaluation || context.announced || node is Sequence || node is Prakriya || node is Scope) return context
        val span = node.grammaticalInvocations().mapNotNull { it.relationSpan() }.minByOrNull { it.start } ?: return context
        observer.beforeSentence(stopAt(span, context))
        return if (node is Invocation || node is Pipeline || node is Quotation) context.copy(announced = true) else context
    }

    private fun stopAt(span: dev.panini.vyakaranam.ast.DocumentSourceSpan, context: ExecutionContext) =
        SentenceStop(context.sourceFile, span, { visibleValues(context) }) { name, value ->
            val changes = name != "फल" && name in vm.sessionNames(context.sessionKey) && name !in context.scope.environment.values
            if (changes) vm.keepValue(context.sessionKey, name, value, context.speaker, context.listener, context.persistSession)
            changes
        }

    private fun judged(condition: ProgramNode, conjuncts: List<Invocation>, context: ExecutionContext, held: Boolean) {
        val observer = context.scope.observer ?: return
        val clauses = listOf(condition) + conjuncts
        observer.conditionJudged(JudgedCondition(context.sourceFile, condition.grammaticalInvocations().firstNotNullOfOrNull { it.relationSpan() },
            clauses.joinToString(" ") { it.sourceText }, held))
    }

    private fun visibleValues(context: ExecutionContext): Map<String, SanskritValue> {
        val phala = dev.panini.execution.binding.PhalaReference.RUNTIME_KEY
        val known = vm.sessionNames(context.sessionKey).mapNotNull { name -> vm.runtimeValue(context.sessionKey, name)?.let { name to it } }.toMap() +
            context.scope.environment.values
        return known.filterKeys { it != phala && it != ACTIVE_RANGE_NAME && !it.startsWith("__") } + listOfNotNull(known[phala]?.let { "फल" to it })
    }

    private fun executeRecurrence(node: Recurrence, context: ExecutionContext): List<ExecutionResult> {
        val analysis = dev.panini.execution.binding.VyakaranamExecutionAdapter.analyzeForMemory(
            Ukti(node.body.sourceText, body = node.body),
        )
        val identity = analysis?.frames?.firstOrNull()?.kriya?.actionIdentity
        val hasAntecedent = identity != null && vm.kriyaMemory(context.sessionKey)
            .matchingActions(identity).isNotEmpty()
        if (!hasAntecedent) {
            return listOf(ExecutionResult.Failure(
                ExecutionError.INVALID_VALUE,
                "पुनः requires a compatible earlier completed action.",
            )).also(context::publish)
        }
        return executeProgramNode(node.body, context)
    }

    private fun executeBody(body: List<ProgramNode>, context: ExecutionContext): List<ExecutionResult> = buildList {
        for (statement in body) {
            val produced = executeProgramNode(statement, context)
            addAll(produced)
            if (produced.endsEarly) break
        }
    }

    private fun executeEvaluatorNode(
        node: ProgramNode,
        context: ExecutionContext,
    ): List<ExecutionResult> = listOf(
        vm.evalParsed(
            Ukti(
                sourceText = node.sourceText,
                body = node,
            ),
            context.sessionKey,
            context.scope,
            context.speaker,
            context.listener,
            evaluateCondition = context.conditionEvaluation,
            persistSession = context.persistSession,
        ),
    ).also(context::publish)

    private fun executeSequenceNode(
        node: Sequence,
        context: ExecutionContext,
    ): List<ExecutionResult> = sequenceExecutor.execute(
        node = node,
        scope = context.scope,
        registry = context.registry,
        sourceFile = context.sourceFile,
        evaluateWhole = { executeEvaluatorNode(node, context) },
        executeNode = { executeProgramNode(it, context) },
        executePipedInvocation = { invocation, scope, injected ->
            executeInvocationNode(
                invocation,
                context.copy(
                    scope = scope,
                    injectedKarman = injected,
                ),
            )
        },
    )

    private fun executeInvocationNode(
        node: Invocation,
        context: ExecutionContext,
    ): List<ExecutionResult> {
        Question.selection(node)?.let { return executeProgramNode(it, context) }
        val operations = context.registry.all().mapTo(mutableSetOf()) { it.nameStem }
        ProcedureInput.means(node, operations)?.let { means ->
            val key = means.pratipadika.referenceKey()
            val named = context.scope.environment.values[key] ?: vm.runtimeValue(context.sessionKey, key)
            (named as? SanskritValue.Shabda)?.text?.takeIf { it != key && it in operations }?.let {
                return executeInvocationNode(ProcedureInput.naming(node, means, it), context) }
        }
        val bound = when (val analysis = LocalAnaphorBinding.analyze(node, context.scope, operations)) {
            is LocalAnaphorBinding.Analysis.Resolved -> analysis.value
            is LocalAnaphorBinding.Analysis.Invalid -> return anaphorFailure(analysis.diagnostic, context)
        }
        val resolved = try { structuredValueExecutor.resolveInvocation(
            bound.invocation, context.structStore, operations,
        ) { name -> bound.scope.environment.values[name] ?: vm.runtimeValue(context.sessionKey, name) }
        } catch (error: ValuePhraseException) { return listOf(error.failure).also(context::publish) }
            ?: return listOf(ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                "A structured field operand could not be resolved.")).also(context::publish)
        val operandContext = context.copy(scope = bound.scope.copy(environment =
            bound.scope.environment.mergedWith(resolved.environment)))
        // भाजकं भाज्यस्य भाजकस्य च शेषं च … यथासङ्ख्यं स्थापय: with its value phrases worked out first, a sentence may be a paired placing.
        if (resolved.invocation !== bound.invocation) when (val paired = PairedPlacement.analyze(resolved.invocation)) {
            PairedPlacement.Analysis.NotPaired -> Unit
            is PairedPlacement.Analysis.Resolved -> return executeSequenceNode(paired.sequence, operandContext)
            is PairedPlacement.Analysis.Invalid -> return listOf(ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                paired.diagnostic.message, diagnostic = ExecutionDiagnostic.from(paired.diagnostic))).also(context::publish)
        }
        // सारण्याः द्वितीयस्य सदस्यस्य प्रथमं सदस्यं गृहाण: the row is found, so its member is taken as from any list.
        if (resolved.invocation !== bound.invocation) (OrdinalObjectLowering.analyze(resolved.invocation) as? OrdinalObjectLowering.Analysis.Resolved)
            ?.let { return executeSequenceNode(it.sequence, operandContext) }
        NaturalUpdate.placing(resolved.invocation)?.let { return executeInvocationNode(it, operandContext) }
        return invocationExecutor.execute(
        PvmInvocationExecutor.Request(
            node = resolved.invocation,
            sessionKey = context.sessionKey,
            scope = operandContext.scope,
            speaker = context.speaker,
            listener = context.listener,
            registry = context.registry,
            sourceFile = context.sourceFile,
            conditionEvaluation = context.conditionEvaluation,
            persistSession = context.persistSession,
            injectedKarman = context.injectedKarman,
            onResult = context.onResult,
            executePrakriya = { executePrakriyaInvocation(it, operandContext) },
        ),
    )
    }

    /** Tests what the sentence says should hold, as a यदि would, and fails where it does not. */
    /** यङ्: the call, then the same call on फल until फल stops changing; a run that never settles fails. */
    private fun executeUntilUnchanged(node: Invocation, again: Invocation, context: ExecutionContext): List<ExecutionResult> {
        var results = executeProgramNode(node.copy(repeatUntilUnchanged = null), context)
        repeat(UntilUnchanged.BOUND) {
            if (results.completion != Completion.NORMAL) return results
            val previous = (results.lastOrNull() as? ExecutionResult.Success)?.typedValue ?: return results
            results = executeProgramNode(again, context)
            val now = (results.lastOrNull() as? ExecutionResult.Success)?.typedValue
            if (results.completion == Completion.NORMAL && now != null && now.semanticallyEquals(previous)) return results
        }
        return listOf(CollectionDiagnostics.failure(UntilUnchanged.unsettled())).also(context::publish)
    }

    /** लृङ्: what would happen. The action runs, then the state is put back; only its result stays as फल. */
    private fun executeTrial(node: Invocation, context: ExecutionContext): List<ExecutionResult> {
        val checkpoint = vm.checkpointSession(context.sessionKey)
        val results = executeProgramNode(node.copy(trial = false), context.copy(onResult = null))
        vm.restoreSession(context.sessionKey, checkpoint)
        (results.lastOrNull() as? ExecutionResult.Success)?.typedValue?.let {
            vm.retainStructuredResult(context.sessionKey, it, context.speaker, context.listener, context.persistSession)
        }
        return results.also(context::publish)
    }

    private fun executeShould(node: Invocation, condition: Invocation, context: ExecutionContext): List<ExecutionResult> {
        fun outcome() = Invocation(dev.panini.vyakaranam.ast.NamaVakya(node.sourceText, node.vakya.padas))
        val holds = outcome()
        val fails = outcome()
        val quiet = context.copy(onResult = null, conditionEvaluation = true)
        val results = conditionalExecutor.execute(PvmConditionalExecutor.Request(
            conditional = Conditional(node.sourceText, condition, holds, fails),
            executeNode = { child, _ -> when {
                child === holds -> if (Prohibitions.isCheck(node.sourceText)) emptyList()
                    else listOf(ExecutionResult.Success("सिद्धम्", "pvm.should"))
                child === fails -> listOf(CollectionDiagnostics.failure(if (Prohibitions.isCheck(node.sourceText))
                    Prohibitions.failure(node.sourceText) else ShouldStatement.failure(node)))
                else -> executeProgramNode(child, quiet)
            } },
            sessionKey = context.sessionKey,
            scope = context.scope,
            speaker = context.speaker,
            listener = context.listener,
            persistSession = context.persistSession,
            structStore = context.structStore,
            resolveValue = { vm.runtimeValue(context.sessionKey, it) },
            onResult = null,
        ))
        val observer = context.scope.observer
        if (observer != null && results.isNotEmpty() && node === context.statement && !Prohibitions.isCheck(node.sourceText)) {
            val failure = (results.last() as? ExecutionResult.Failure)?.message
            val goOn = observer.checked(ProgramCheck(context.sourceFile, node.relationSpan(), ProgramChecks.text(node), failure))
            if (failure != null && goOn) return emptyList()
        }
        // A prohibition that holds leaves the last result as it was.
        if (results.isEmpty() || (Prohibitions.isCheck(node.sourceText) && results.last() is ExecutionResult.Success &&
                (results.last() as ExecutionResult.Success).operation != "pvm.should")) return emptyList()
        return listOf(results.last()).also(context::publish)
    }

    private val watched = java.util.concurrent.ConcurrentHashMap<String, List<SanskritValue?>>()

    /** यदा यदा: the rule is judged where one of its names has changed; फल stays what the sentence before it made. */
    private fun executeWhenever(node: Conditional, watch: dev.panini.vyakaranam.ast.StandingWatch,
        context: ExecutionContext): List<ExecutionResult> {
        watch.note?.let { note ->
            FormerValue.note(note, watch.names, { context.scope.environment.values[it] ?: vm.runtimeValue(context.sessionKey, it) }) { name, value ->
                vm.keepValue(context.sessionKey, name, value, context.speaker, context.listener, context.persistSession) }
            return emptyList()
        }
        val key = "${context.sessionKey}\n${watch.id}"
        fun now() = watch.names.map { context.scope.environment.values[it] ?: vm.runtimeValue(context.sessionKey, it) }
        val before = watched.put(key, now()).orEmpty()
        if (watch.declares || !Whenever.changed(before, watched.getValue(key))) return emptyList()
        val result = dev.panini.execution.binding.PhalaReference.RUNTIME_KEY
        return vm.withRestoredBinding(context.sessionKey, result, context.persistSession) {
            executeConditionalNode(node.copy(watch = null), context)
        }.also { watched[key] = now() }
    }

    private fun executeConditionalNode(
        node: Conditional,
        context: ExecutionContext,
    ): List<ExecutionResult> {
        if (node.relation == dev.panini.vyakaranam.ast.ConditionalRelation.FALLBACK) return executeFallback(node, context)
        node.watch?.let { return executeWhenever(node, it, context) }
        val condition = node.condition as? Invocation
        val bound = condition?.let {
            when (val analysis = LocalAnaphorBinding.analyze(it, context.scope,
                context.registry.all().mapTo(mutableSetOf()) { operation -> operation.nameStem })) {
                is LocalAnaphorBinding.Analysis.Resolved -> analysis.value
                is LocalAnaphorBinding.Analysis.Invalid -> return anaphorFailure(analysis.diagnostic, context)
            }
        }
        val conditionContext = bound?.let { context.copy(scope = it.scope) } ?: context
        return conditionalExecutor.execute(
        PvmConditionalExecutor.Request(
            conditional = bound?.let { node.copy(condition = it.invocation) } ?: node,
            executeNode = { child, conditionEvaluation ->
                executeProgramNode(
                    child,
                    if (conditionEvaluation) {
                        conditionContext.copy(onResult = null, conditionEvaluation = true)
                    } else context,
                )
            },
            sessionKey = context.sessionKey,
            scope = conditionContext.scope,
            speaker = context.speaker,
            listener = context.listener,
            persistSession = context.persistSession,
            structStore = context.structStore,
            resolveValue = { vm.runtimeValue(context.sessionKey, it) },
            onResult = context.onResult,
            onJudged = { held -> judged(node.condition, node.conjuncts, context, held) },
        ),
    )
    }

    /**
     * A … अन्यथा B: A runs with its results held back. If none failed they are published and stand. If one failed, what
     * A did before it stands (a print is not taken back), the failure is dropped, its message is bound to दोष ("the
     * fault") for B alone, and B runs in its place.
     */
    private fun executeFallback(node: Conditional, context: ExecutionContext): List<ExecutionResult> {
        val attempt = executeProgramNode(node.consequent, context.copy(onResult = null))
        val failure = attempt.firstOrNull { it.completion == Completion.FAILED }
            ?: return attempt.also(context::publish)
        // अन्यथा रिक्तत्वात्: only a failure with that cause is handled; any other goes on unhandled.
        val cause = node.cause
        if (cause != null && !FailureCause.matches(cause, (failure as? ExecutionResult.Failure)?.diagnostic))
            return attempt.also(context::publish)
        val alternate = requireNotNull(node.alternate) { "अन्यथा needs an alternate action." }
        val done = attempt.takeWhile { it.completion != Completion.FAILED }.also(context::publish)
        val scope = context.scope.copy(environment = context.scope.environment.with(FAULT_NAME,
            SanskritValue.Shabda(failure.faultMessage())))
        return done + executeProgramNode(alternate, context.copy(scope = scope))
    }

    private fun anaphorFailure(
        diagnostic: LocalAnaphorBinding.Diagnostic,
        context: ExecutionContext,
    ): List<ExecutionResult> = listOf(ExecutionResult.Failure(
        ExecutionError.INVALID_VALUE,
        with(LocalAnaphorBinding) { diagnostic.render() },
        diagnostic = with(LocalAnaphorBinding) { diagnostic.executionDiagnostic() },
    )).also(context::publish)

    /** The members a form visits: one reading for every form ([membersOf]). */
    private fun members(source: String, bound: LocalAnaphorBinding.Bound, context: ExecutionContext): SanskritValue.Suchi? =
        membersOf(bound.scope.environment.values[source] ?: vm.runtimeValue(context.sessionKey, source))

    private fun notACollection(context: ExecutionContext): List<ExecutionResult> =
        listOf(CollectionDiagnostics.failure(CollectionDiagnostics.notACollection())).also(context::publish)

    private fun executeForEach(loop: ForEach, context: ExecutionContext): List<ExecutionResult> {
        val whole = Invocation(dev.panini.vyakaranam.ast.NamaVakya(loop.collection.sourceText, listOf(loop.collection)))
        val bound = when (val analysis = LocalAnaphorBinding.analyze(whole, context.scope)) {
            is LocalAnaphorBinding.Analysis.Resolved -> analysis.value
            is LocalAnaphorBinding.Analysis.Invalid -> return anaphorFailure(analysis.diagnostic, context)
        }
        val source = (bound.invocation.vakya.padas.single() as dev.panini.vyakaranam.ast.SubantaPada)
            .pratipadika.referenceKey()
        val value = members(source, bound, context) ?: return notACollection(context)
        val items = value.items
        val companions = loop.companions.map { companion ->
            val listBound = when (val analysis = LocalAnaphorBinding.analyze(Invocation(dev.panini.vyakaranam.ast.NamaVakya(
                companion.collection.sourceText, listOf(companion.collection))), context.scope)) {
                is LocalAnaphorBinding.Analysis.Resolved -> analysis.value
                is LocalAnaphorBinding.Analysis.Invalid -> return anaphorFailure(analysis.diagnostic, context)
            }
            val listName = (listBound.invocation.vakya.padas.single() as dev.panini.vyakaranam.ast.SubantaPada).pratipadika.referenceKey()
            val list = members(listName, listBound, context) ?: return notACollection(context)
            if (list.items.size != items.size) return listOf(CollectionDiagnostics.failure(
                CollectionDiagnostics.unequal(list.items.size, items.size))).also(context::publish)
            companion.member to list.items
        }
        val name = loop.member.pratipadika.referenceKey()
        val indexName = loop.index?.pratipadika?.referenceKey()
        val previousSelection = loop.relativeSelections.singleOrNull {
            it.direction == dev.panini.vyakaranam.ast.CollectionRelativeDirection.PREVIOUS
        }
        val nextSelection = loop.relativeSelections.singleOrNull {
            it.direction == dev.panini.vyakaranam.ast.CollectionRelativeDirection.NEXT
        }
        val previousName = previousSelection?.binding?.pratipadika?.referenceKey()
        val nextName = nextSelection?.binding?.pratipadika?.referenceKey()
        val previousIsPlural = previousSelection?.cardinality ==
            dev.panini.vyakaranam.ast.CollectionRelativeCardinality.ITEMS
        val nextIsPlural = nextSelection?.cardinality ==
            dev.panini.vyakaranam.ast.CollectionRelativeCardinality.ITEMS
        val reduction = loop.reduction
        val accumulatorName = reduction?.accumulator?.pratipadika?.referenceKey()
        var accumulator: SanskritValue? = reduction?.let {
            value.items.firstOrNull() ?: return listOf(CollectionDiagnostics.failure(CollectionDiagnostics.empty())).also(context::publish)
        }
        data class Iteration(
            val ordinal: Int,
            val member: SanskritValue,
            val index: SanskritValue,
            val previous: SanskritValue?,
            val next: SanskritValue?,
        )
        val iterations = items.mapIndexedNotNull { index, item ->
            if (reduction != null && index == 0) return@mapIndexedNotNull null
            if (previousName != null && !previousIsPlural && index == 0 ||
                nextName != null && !nextIsPlural && index == items.lastIndex) {
                return@mapIndexedNotNull null
            }
            val position = index + 1L
            Iteration(index, item, SanskritValue.Sankhya(position,
                renderSankhyaResult(position) ?: position.toString()),
                if (previousIsPlural) SanskritValue.Suchi(items.take(index), value.memberType) else items.getOrNull(index - 1),
                if (nextIsPlural) SanskritValue.Suchi(items.drop(index + 1), value.memberType) else items.getOrNull(index + 1))
        }
        return buildList {
            if (reduction != null && items.size == 1) {
                val initial = requireNotNull(accumulator)
                val result = ExecutionResult.Success(
                    initial.toDisplayText(), "सङ्ग्रहः", typedValue = initial,
                )
                add(result)
                context.publish(result)
            }
            for (iteration in iterations) {
                val budget = vm.executionLimits.maxConditionIterations
                if (budget != null && iteration.ordinal.toLong() >= budget) {
                    val failure = ExecutionResult.Failure(ExecutionError.ACTION_FAILED,
                        "Collection iteration exhausted its host execution budget.")
                    add(failure)
                    context.publish(failure)
                    break
                }
                val active = if (!loop.sequential) iteration else {
                    val current = membersOf(vm.runtimeValue(context.sessionKey, source)
                        ?: context.scope.environment.values[source])
                    if (current == null || current.items.size != items.size) {
                        val failure = ExecutionResult.Failure(
                            ExecutionError.INVALID_VALUE,
                            "क्रमशः collection iteration requires '$source' to remain a list of ${items.size} members.",
                        )
                        add(failure)
                        context.publish(failure)
                        break
                    }
                    val index = iteration.ordinal
                    iteration.copy(
                        member = current.items[index],
                        previous = if (previousIsPlural)
                            SanskritValue.Suchi(current.items.take(index), current.memberType)
                        else current.items.getOrNull(index - 1),
                        next = if (nextIsPlural)
                            SanskritValue.Suchi(current.items.drop(index + 1), current.memberType)
                        else current.items.getOrNull(index + 1),
                    )
                }
                val memberBindings = ProcedureLocalBindings.member(context.scope.procedureBindings, name,
                    active.member, loop.member)
                val indexBindings = if (indexName == null) memberBindings else ProcedureLocalBindings.member(
                    memberBindings, indexName, active.index, loop.index)
                val previousBindings = if (previousName == null) indexBindings else ProcedureLocalBindings.member(
                    indexBindings, previousName, requireNotNull(active.previous), previousSelection.binding)
                val loopBindings = if (nextName == null) previousBindings else ProcedureLocalBindings.member(
                    previousBindings, nextName, requireNotNull(active.next), nextSelection.binding)
                val reductionBindings = companions.fold(if (accumulatorName == null) loopBindings else ProcedureLocalBindings.member(
                    loopBindings, accumulatorName, requireNotNull(accumulator), reduction.accumulator)) { bindings, (member, list) ->
                    ProcedureLocalBindings.member(bindings, member.pratipadika.referenceKey(), list[active.ordinal], member) }
                val loopEnvironment = context.scope.environment
                    .mergedWith(ValueEnvironment.live(memberBindings.values))
                    .let { environment -> if (reductionBindings === memberBindings) environment else
                        environment.mergedWith(ValueEnvironment.live(reductionBindings.values)) }
                val scope = context.scope.copy(
                    environment = loopEnvironment,
                    procedureBindings = reductionBindings,
                )
                val executeBody = {
                    executeProgramNode(loop.body, context.copy(scope = scope,
                        loopDepth = context.loopDepth + 1,
                        onResult = { context.publish(it.consumeLoopBreak()) }))
                }
                fun withRestored(names: List<String>, action: () -> List<ExecutionResult>): List<ExecutionResult> {
                    val current = names.firstOrNull() ?: return action()
                    return vm.withRestoredBinding(context.sessionKey, current, context.persistSession) {
                        withRestored(names.drop(1), action)
                    }
                }
                val produced = withRestored(
                    listOfNotNull(name, indexName, previousName, nextName, accumulatorName) +
                        companions.map { it.first.pratipadika.referenceKey() }, executeBody)
                addAll(produced.map(ExecutionResult::consumeLoopBreak))
                if (reduction != null && !produced.endsEarly) {
                    val next = produced.filterIsInstance<ExecutionResult.Success>().lastOrNull()?.typedValue
                    if (next == null) {
                        val failure = ExecutionResult.Failure(
                            ExecutionError.INVALID_VALUE,
                            "प्रतिसदस्यं फलम् अपेक्षितम्। (Reduction body must produce one typed result for the next accumulator)",
                        )
                        add(failure)
                        context.publish(failure)
                        break
                    }
                    accumulator = next
                }
                if (produced.endsEarly) break
            }
        }
    }

    /** Executes the grammatical relative operand directly; no source-visible binding is fabricated. */
    private fun executeCollectionRelativeAction(
        expression: CollectionRelativeAction,
        context: ExecutionContext,
    ): List<ExecutionResult> {
        val whole = Invocation(dev.panini.vyakaranam.ast.NamaVakya(
            expression.collection.sourceText,
            listOf(expression.collection),
        ))
        val bound = when (val analysis = LocalAnaphorBinding.analyze(whole, context.scope)) {
            is LocalAnaphorBinding.Analysis.Resolved -> analysis.value
            is LocalAnaphorBinding.Analysis.Invalid -> return anaphorFailure(analysis.diagnostic, context)
        }
        val source = (bound.invocation.vakya.padas.single() as dev.panini.vyakaranam.ast.SubantaPada)
            .pratipadika.referenceKey()
        val items = members(source, bound, context)?.items ?: return notACollection(context)

        val pairs = sequence {
            for (currentIndex in items.indices) {
                val relatives = when (expression.operand.direction) {
                    CollectionRelativeDirection.NEXT ->
                        if (expression.operand.cardinality == CollectionRelativeCardinality.ITEM)
                            listOfNotNull(items.getOrNull(currentIndex + 1))
                        else items.drop(currentIndex + 1)
                    CollectionRelativeDirection.PREVIOUS ->
                        if (expression.operand.cardinality == CollectionRelativeCardinality.ITEM)
                            listOfNotNull(items.getOrNull(currentIndex - 1))
                        else items.take(currentIndex)
                }
                relatives.forEach { yield(items[currentIndex] to it) }
            }
        }

        return buildList {
            for ((ordinal, pair) in pairs.withIndex()) {
                val budget = vm.executionLimits.maxConditionIterations
                if (budget != null && ordinal.toLong() >= budget) {
                    val failure = ExecutionResult.Failure(
                        ExecutionError.ACTION_FAILED,
                        "Collection-relative action exhausted its host execution budget.",
                    )
                    add(failure); context.publish(failure); break
                }
                val operands = ExecutionExpression.Coordination(listOf(
                    ExecutionExpression.TypedOperand(pair.first, dev.panini.core.SupAffix.AM),
                    ExecutionExpression.TypedOperand(pair.second, dev.panini.core.SupAffix.AM),
                ))
                val actionResult = vm.evalParsed(
                    Ukti(expression.action.sourceText, body = expression.actionInvocation()),
                    context.sessionKey,
                    bound.scope,
                    context.speaker,
                    context.listener,
                    injectedBindings = mapOf(dev.panini.core.Karaka.KARMAN to operands),
                    persistSession = context.persistSession,
                ).let { result ->
                    if (result is ExecutionResult.Failure) result.copy(
                        message = "Collection-relative action '${expression.action.dhatu.mulaDhatu}' failed: ${result.message}",
                    ) else result
                }
                add(actionResult); context.publish(actionResult)
                if (actionResult !is ExecutionResult.Success) break

                val continuation = expression.continuation ?: continue
                val continued = executeProgramNode(
                    continuation,
                    context.copy(
                        scope = bound.scope.copy(environment = bound.scope.environment.mergedWith(
                            ValueEnvironment(mapOf(PIPE_OPERAND to
                                (actionResult.typedValue ?: SanskritValue.of(actionResult.value)))),
                        )),
                        loopDepth = context.loopDepth + 1,
                        injectedKarman = InjectedKarmanBinding(PIPE_OPERAND, actionResult.typedValue),
                        onResult = { context.publish(it.consumeLoopBreak()) },
                    ),
                )
                addAll(continued.map(ExecutionResult::consumeLoopBreak))
                if (continued.endsEarly) break
            }
        }
    }

    /** Keeps the members the यद् clause holds for, then runs the main clause with तद् naming them. */
    private fun executeRelativeSelection(
        node: dev.panini.vyakaranam.ast.RelativeSelection,
        context: ExecutionContext,
    ): List<ExecutionResult> {
        fun failed(error: ExecutionError, message: String) =
            listOf(ExecutionResult.Failure(error, message)).also(context::publish)
        val whole = Invocation(dev.panini.vyakaranam.ast.NamaVakya(node.collection.sourceText, listOf(node.collection)))
        val bound = when (val analysis = LocalAnaphorBinding.analyze(whole, context.scope)) {
            is LocalAnaphorBinding.Analysis.Resolved -> analysis.value
            is LocalAnaphorBinding.Analysis.Invalid -> return anaphorFailure(analysis.diagnostic, context)
        }
        val source = (bound.invocation.vakya.padas.single() as dev.panini.vyakaranam.ast.SubantaPada)
            .pratipadika.referenceKey()
        val sourceValue = bound.scope.environment.values[source] ?: vm.runtimeValue(context.sessionKey, source)
        val collection = members(source, bound, context) ?: return notACollection(context)
        val items = collection.items
        val name = dev.panini.vyakaranam.ast.RelativeSelection.RELATIVE
        fun scoped(value: SanskritValue): ExecutionScope {
            val bindings = ProcedureLocalBindings.member(context.scope.procedureBindings, name, value, node.member)
            return context.scope.copy(
                environment = context.scope.environment.mergedWith(ValueEnvironment.live(bindings.values)),
                procedureBindings = bindings,
            )
        }
        val selected = mutableListOf<SanskritValue>()
        val done = mutableListOf<ExecutionResult>()
        for ((index, item) in items.withIndex()) {
            val budget = vm.executionLimits.maxConditionIterations
            if (budget != null && index.toLong() >= budget)
                return done + failed(ExecutionError.ACTION_FAILED, "A यद् clause exhausted its host execution budget.")
            // वा: a member fits by the first test that holds.
            var fits = !node.disjunctive
            for ((test, predicate) in node.predicates.withIndex()) {
            val tested = testedMember(sourceValue, item).let { value ->
                val key = node.keys.getOrNull(test) ?: return@let value
                try { valueUnderKey(value, key) } catch (error: PersistentListOperationException) {
                    return done + listOf(error.diagnostic?.let(CollectionDiagnostics::failure)
                        ?: ExecutionResult.Failure(ExecutionError.INVALID_VALUE, error.message.orEmpty())).also(context::publish)
                }
            }
            val result = vm.withRestoredBinding(context.sessionKey, name, context.persistSession) {
                evaluateTest(predicate, scoped(tested), context)
            }
            if (result is ExecutionResult.Failure) return done + listOf(result.copy(
                message = "यद्वाक्यं न सिद्धम्। (The यद् clause failed for member ${index + 1}: ${result.message})")).also(context::publish)
            val holds = (result as? ExecutionResult.Success)?.let {
                it.conditionValue ?: (it.typedValue as? SanskritValue.Satya)?.boolean
            } ?: return done + failed(ExecutionError.INVALID_VALUE, "A यद् clause must state something true or false.")
            if (holds == node.disjunctive) { fits = node.disjunctive; break }
            }
            if (!fits) continue
            if (!node.distributive) { selected += item; if (node.first) break; continue }
            // यः यः … तं तम्: the main clause is done for this member before the next is tested.
            val produced = vm.withRestoredBinding(context.sessionKey, name, context.persistSession) {
                executeProgramNode(node.boundMain(), context.copy(scope = scoped(item), loopDepth = context.loopDepth + 1,
                    onResult = { context.publish(it.consumeLoopBreak()) }))
            }
            done += produced.map(ExecutionResult::consumeLoopBreak)
            if (produced.endsEarly) break
        }
        if (node.distributive) return done
        val value = try {
            relativeSelection(SanskritValue.Suchi(selected, collection.memberType), node.number)
        } catch (error: RelativeCountException) {
            return listOf(CollectionDiagnostics.failure(error.diagnostic)).also(context::publish)
        }
        return vm.withRestoredBinding(context.sessionKey, name, context.persistSession) {
            executeProgramNode(node.boundMain(), context.copy(scope = scoped(value)))
        }
    }

    /** The test of one member: its fields and value phrases are worked out for that member. */
    private fun evaluateTest(test: Invocation, scope: ExecutionScope, context: ExecutionContext): ExecutionResult {
        // न over the clause's predicate denies its truth, as in a यदि condition (PvmConditionalExecutor).
        val isNishedha = { pada: dev.panini.vyakaranam.ast.Pada ->
            pada is dev.panini.vyakaranam.ast.AvyayaPada && pada.function == dev.panini.vyakaranam.ast.AvyayaFunction.NISHEDHA }
        if (test.vakya.padas.any(isNishedha)) {
            val padas = test.vakya.padas.filterNot(isNishedha)
            val affirmative = test.copy(vakya = when (val original = test.vakya) {
                is dev.panini.vyakaranam.ast.AkhyataVakya -> original.copy(padas = padas)
                is dev.panini.vyakaranam.ast.NamaVakya -> original.copy(padas = padas)
            })
            val result = evaluateTest(affirmative, scope, context)
            val success = result as? ExecutionResult.Success ?: return result
            val truth = success.conditionValue ?: (success.typedValue as? SanskritValue.Satya)?.boolean ?: return result
            return success.copy(value = if (truth) "असत्यम्" else "सत्यम्", typedValue = SanskritValue.Satya(!truth),
                conditionValue = !truth)
        }
        val resolved = try { structuredValueExecutor.resolveInvocation(test, context.structStore,
            context.registry.all().mapTo(mutableSetOf()) { it.nameStem }) { name ->
            scope.environment.values[name] ?: vm.runtimeValue(context.sessionKey, name)
        } } catch (error: ValuePhraseException) { return error.failure }
            ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "A structured field operand could not be resolved.")
        return vm.evalParsed(Ukti(test.sourceText, body = resolved.invocation), context.sessionKey,
            scope.copy(environment = scope.environment.mergedWith(resolved.environment)),
            context.speaker, context.listener, evaluateCondition = true, persistSession = context.persistSession)
    }

    private fun executeQuantifiedCollectionPredicate(
        expression: QuantifiedCollectionPredicate,
        context: ExecutionContext,
    ): List<ExecutionResult> {
        val whole = Invocation(dev.panini.vyakaranam.ast.NamaVakya(
            expression.collection.sourceText,
            listOf(expression.collection),
        ))
        val bound = when (val analysis = LocalAnaphorBinding.analyze(whole, context.scope)) {
            is LocalAnaphorBinding.Analysis.Resolved -> analysis.value
            is LocalAnaphorBinding.Analysis.Invalid -> return anaphorFailure(analysis.diagnostic, context)
        }
        val source = (bound.invocation.vakya.padas.single() as dev.panini.vyakaranam.ast.SubantaPada)
            .pratipadika.referenceKey()
        val items = members(source, bound, context)?.items ?: return notACollection(context)
        val memberName = expression.member.pratipadika.referenceKey()
        val trace = mutableListOf<String>()
        var inspected = 0
        var truth = expression.quantifier == CollectionQuantifier.ALL
        for ((index, item) in items.withIndex()) {
            val budget = vm.executionLimits.maxConditionIterations
            if (budget != null && index.toLong() >= budget) {
                return listOf(ExecutionResult.Failure(
                    ExecutionError.ACTION_FAILED,
                    "Collection predicate exhausted its host execution budget.",
                    trace,
                )).also(context::publish)
            }
            val memberBindings = ProcedureLocalBindings.member(
                context.scope.procedureBindings,
                memberName,
                item,
                expression.member,
            )
            val predicateScope = context.scope.copy(
                environment = context.scope.environment.mergedWith(ValueEnvironment.live(memberBindings.values)),
                procedureBindings = memberBindings,
            )
            val predicateResult = vm.withRestoredBinding(context.sessionKey, memberName, context.persistSession) {
                evaluateTest(expression.predicate, predicateScope, context)
            }
            val matches = when (predicateResult) {
                is ExecutionResult.Success -> predicateResult.conditionValue
                    ?: (predicateResult.typedValue as? SanskritValue.Satya)?.boolean
                    ?: return listOf(ExecutionResult.Failure(
                        ExecutionError.INVALID_VALUE,
                        "सदस्यपरीक्षायाः फलं सत्यम् असत्यं वा भवेत्। (The quantified member predicate must produce a truth value)",
                        trace + predicateResult.trace,
                    )).also(context::publish)
                is ExecutionResult.Failure -> return listOf(predicateResult.copy(
                    message = "सदस्यस्य परीक्षा न सिद्धा। (Collection predicate failed for member ${index + 1}: ${predicateResult.message})",
                    trace = trace + predicateResult.trace,
                )).also(context::publish)
                else -> return listOf(ExecutionResult.Failure(
                    ExecutionError.ACTION_FAILED,
                    "सदस्यपरीक्षायाः फलं सत्यम् असत्यं वा भवेत्। (Collection predicate could not resolve member ${index + 1} to truth)",
                    trace + predicateResult.trace,
                )).also(context::publish)
            }
            inspected++
            trace += "Member ${index + 1} ('${item.toDisplayText()}') satisfies predicate: $matches."
            if (expression.quantifier == CollectionQuantifier.ANY && matches) {
                truth = true
                break
            }
            if (expression.quantifier == CollectionQuantifier.ALL && !matches) {
                truth = false
                break
            }
        }
        val value = SanskritValue.Satya(truth)
        return listOf(ExecutionResult.Success(
            value.toDisplayText(),
            "pvm.collection-${expression.quantifier.name.lowercase()}",
            trace + "Inspected $inspected of ${items.size} collection members.",
            typedValue = value,
            conditionValue = truth,
        )).also(context::publish)
    }

    private data class ExecutionContext(
        val sessionKey: String,
        val scope: ExecutionScope,
        val speaker: String,
        val listener: String,
        val registry: PrakriyaRegistry,
        val sourceFile: String?,
        val structStore: MutableMap<String, TaddhitaStruct>,
        val structSchemas: Map<String, TaddhitaStructSchema>,
        val onResult: ((ExecutionResult) -> Unit)?,
        val persistSession: Boolean,
        val conditionEvaluation: Boolean = false,
        val injectedKarman: InjectedKarmanBinding? = null,
        val loopDepth: Int = 0,
        /** The catalog before this executor added its declared procedures, so they are added once. */
        val dhatuCatalog: OperationCatalog? = null,
        /** The observer was told of the sentence this context works out. */
        val announced: Boolean = false,
        /** The program's own sentence being run. A check that is one is judged by the observer; one within a chain is not. */
        val statement: ProgramNode? = null,
    ) {
        fun publish(result: ExecutionResult) {
            onResult?.invoke(result)
        }

        fun publish(results: Iterable<ExecutionResult>) {
            results.forEach(::publish)
        }
    }

    private fun executeWhileLoop(
        loop: WhileLoop,
        context: ExecutionContext,
    ): List<ExecutionResult> = loopExecutor.execute(
        PvmLoopExecutor.Request(
            loop = loop,
            scope = context.scope,
            structStore = context.structStore,
            structSchemas = context.structSchemas,
            hostBudget = vm.executionLimits.maxConditionIterations,
            executeNode = { node, scope, conditionEvaluation ->
                executeProgramNode(
                    node,
                    context.copy(
                        scope = scope,
                        conditionEvaluation = conditionEvaluation,
                        loopDepth = if (node === loop.body) context.loopDepth + 1 else context.loopDepth,
                        onResult = if (node === loop.body) {
                            { result -> context.publish(result.consumeLoopBreak()) }
                        } else context.onResult,
                    ),
                )
            },
            evaluateCondition = { invocation, scope ->
                vm.evalParsed(
                    Ukti(sourceText = invocation.sourceText, body = invocation),
                    context.sessionKey,
                    scope,
                    context.speaker,
                    context.listener,
                    evaluateCondition = true,
                    persistSession = context.persistSession,
                )
            },
            resolveCondition = {
                when (val analysis = LocalAnaphorBinding.analyze(it, context.scope,
                    context.registry.all().mapTo(mutableSetOf()) { operation -> operation.nameStem })) {
                    is LocalAnaphorBinding.Analysis.Invalid -> PvmLoopExecutor.ConditionResolution.Invalid(
                        ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                            with(LocalAnaphorBinding) { analysis.diagnostic.render() },
                            diagnostic = with(LocalAnaphorBinding) {
                                analysis.diagnostic.executionDiagnostic()
                            }),
                    )
                    is LocalAnaphorBinding.Analysis.Resolved -> {
                        val bound = analysis.value
                        try { structuredValueExecutor.resolveInvocation(bound.invocation, context.structStore,
                            context.registry.all().mapTo(mutableSetOf()) { it.nameStem }) { name ->
                            bound.scope.environment.values[name] ?: vm.runtimeValue(context.sessionKey, name)
                        }
                            ?.let { resolved -> PvmLoopExecutor.ConditionResolution.Resolved(resolved.copy(
                                environment = bound.scope.environment.mergedWith(resolved.environment),
                            )) }
                            ?: PvmLoopExecutor.ConditionResolution.Invalid(ExecutionResult.Failure(
                                ExecutionError.INVALID_VALUE,
                                "A structured attribute used by the loop condition could not be resolved.",
                            )) } catch (error: ValuePhraseException) { PvmLoopExecutor.ConditionResolution.Invalid(error.failure) }
                    }
                }
            },
            resolveValue = { vm.runtimeValue(context.sessionKey, it) },
            onResult = context.onResult,
            beforeNextTurn = {
                context.scope.observer?.let { observer -> loop.condition.relationSpan()?.let { observer.beforeCondition(stopAt(it, context)) } }
            },
            onJudged = { held -> judged(loop.condition, loop.conjuncts, context, held) },
        ),
    )

    fun evalProject(
        entryFile: File,
        sessionKey: String?,
        scope: ExecutionScope,
        speaker: String,
        listener: String,
        onResult: ((ExecutionResult) -> Unit)? = null,
        persistSession: Boolean = sessionKey != null,
    ): List<ExecutionResult> {
        val registry = projectLoader.loadLibraryRegistry(entryFile, HostDiagnostics.readProgram(entryFile))

        val effectiveSessionKey = sessionKey
            ?: "project-${entryFile.nameWithoutExtension}-${System.currentTimeMillis()}"
        return evalScript(
            HostDiagnostics.readProgram(entryFile),
            sourceFile = entryFile.name,
            sessionKey = effectiveSessionKey,
            scope = scope,
            speaker = speaker,
            listener = listener,
            prakriyaRegistry = registry,
            onResult = onResult,
            persistSession = persistSession,
        )
    }

    fun evalFile(
        file: File,
        sessionKey: String?,
        scope: ExecutionScope,
        speaker: String,
        listener: String,
        onResult: ((ExecutionResult) -> Unit)? = null,
        persistSession: Boolean = sessionKey != null,
    ): List<ExecutionResult> = try {
        val source = HostDiagnostics.readProgram(file)
        if (projectLoader.hasSiblingSource(file)) {
            evalProject(file, sessionKey, scope, speaker, listener, onResult, persistSession)
        } else {
            evalScript(
                source, sourceFile = file.name, sessionKey = sessionKey, scope = scope, speaker = speaker,
                listener = listener, onResult = onResult, persistSession = persistSession,
            )
        }
    } catch (failure: HostException) {
        listOf(failure.toFailure()).also { failures -> failures.forEach { onResult?.invoke(it) } }
    }

    fun executePrakriyaInvocation(
        invocation: PrakriyaInvocation,
        sessionKey: String,
        scope: ExecutionScope,
        speaker: String,
        listener: String,
        registry: PrakriyaRegistry,
        callerSourceFile: String? = null,
        onResult: ((ExecutionResult) -> Unit)? = null,
        persistSession: Boolean = true,
    ): List<ExecutionResult> = executePrakriyaInvocation(
        invocation,
        ExecutionContext(
            sessionKey = sessionKey,
            scope = scope,
            speaker = speaker,
            listener = listener,
            registry = registry,
            sourceFile = callerSourceFile,
            structStore = mutableMapOf(),
            structSchemas = emptyMap(),
            onResult = onResult,
            persistSession = persistSession,
        ),
    )

    private fun executePrakriyaInvocation(
        invocation: PrakriyaInvocation,
        context: ExecutionContext,
        retainResult: Boolean = true,
    ): List<ExecutionResult> {
        vm.executionMetrics.recordPrakriyaCall()
        vm.executionLimits.maxCallDepth?.let { limit ->
            if (callDepth >= limit) return listOf(callDepthFailure("Procedure calls exceeded the host depth limit of $limit."))
        }
        // A procedure without parameters is a named part of its caller: what it sets stays with the caller.
        // An invalid signature is reported by the executor itself.
        val ownsCall = runCatching { invocation.kriya.signature.parameters.isNotEmpty() }.getOrDefault(true)
        val localStructStore = if (ownsCall) context.structStore.toMutableMap() else context.structStore
        // Each call owns what it assigns: it starts from the caller's values in its own session, so a
        // recursive call cannot overwrite its caller's working values. Only the result returns.
        val callKey = if (!ownsCall) context.sessionKey else "${context.sessionKey}#${invocation.kriya.nameStem}-${callCounter.incrementAndGet()}"
        if (ownsCall) vm.forkSession(context.sessionKey, callKey)
        // Program state is fixed when the outermost call begins: what the program had set, and its inputs.
        val program = programNames[context.sessionKey]
            ?: (vm.sessionNames(context.sessionKey) + context.scope.environment.values.keys)
        if (ownsCall) programNames[callKey] = program
        callDepth++
        context.scope.observer?.procedureEntered(invocation.kriya.nameStem)
        val results = try {
            prakriyaExecutor.execute(
            PrakriyaExecutor.Request(
                invocation = invocation,
                scope = context.scope,
                registry = context.registry,
                callerSourceFile = context.sourceFile,
                resolveValue = { vm.runtimeValue(context.sessionKey, it) },
                executeBody = { program, scope, sourceFile ->
                    executeProgramNode(
                        program,
                        context.copy(
                            sessionKey = callKey,
                            persistSession = !ownsCall && context.persistSession,
                            scope = scope,
                            sourceFile = sourceFile,
                            structStore = localStructStore,
                            structSchemas = context.structSchemas,
                            injectedKarman = null,
                            announced = false,
                        ),
                    )
                },
            ),
            )
        } catch (overflow: StackOverflowError) {
            listOf(callDepthFailure("Procedure calls exhausted the host stack at depth $callDepth."))
        } finally {
            callDepth--
            context.scope.observer?.procedureLeft(invocation.kriya.nameStem)
            if (ownsCall) {
                vm.returnFromCall(callKey, context.sessionKey, program)
                vm.discardSession(callKey)
                programNames.remove(callKey)
            }
        }
        if (retainResult) (results.lastOrNull() as? ExecutionResult.Success)?.let { result ->
            vm.retainStructuredResult(context.sessionKey, result.typedValue ?: SanskritValue.of(result.value),
                context.speaker, context.listener, context.persistSession)
        }
        return results
    }


    /**
     * लघु + टा प्रति + वि + भजँ: a declared procedure is an operation like a dhātu's, so a collection action
     * may take it as its instrumental callback. Each one takes the visited member as its one कर्मन् and runs
     * in the caller's session as an ordinary call, so it reads the caller's values and keeps its own.
     */
    private fun withProcedureCallbacks(context: ExecutionContext): ExecutionContext {
        val procedures = context.registry.all()
        if (procedures.isEmpty()) return context
        val dhatus = context.dhatuCatalog ?: context.scope.operationCatalog
        val callbacks = OperationCatalog(
            operationsForUpadesha = { name ->
                dhatus.resolveAll(name).ifEmpty {
                    listOfNotNull(context.registry.resolve(name, context.sourceFile)?.let { kriya ->
                        DhatuOperation(
                            signature = OperationSignature(listOf(KarakaRequirement(dev.panini.core.Karaka.KARMAN,
                                maximumMembers = kriya.signature.parameters.size.coerceAtLeast(1)))),
                            action = ProcedureCallback(kriya, context),
                        )
                    })
                }
            },
            dhatus = { dhatus.entries.map { it.dhatu }.distinct() },
        )
        return context.copy(scope = context.scope.copy(operationCatalog = callbacks), dhatuCatalog = dhatus)
    }

    /** A declared procedure called once per visited member, its result returned as the callback's. */
    private inner class ProcedureCallback(
        private val kriya: dev.panini.execution.Prakriya,
        private val caller: ExecutionContext,
    ) : DhatuAction(kriya.nameStem, "प्रक्रिया ${kriya.nameStem}") {
        override fun execute(context: dev.panini.execution.ExecutionContext, operation: DhatuOperation): ExecutionResult {
            // A unary action passes the visited member; a fold passes its accumulator and the member, in that
            // order, to a procedure that declares two parameters.
            val arity = kriya.signature.parameters.size.coerceAtLeast(1)
            val members = context.bindings[dev.panini.core.Karaka.KARMAN]?.let(context::resolveValues).orEmpty()
            if (members.size != arity) return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                "प्रक्रिया ${kriya.nameStem} declares $arity parameter(s) but the action passes ${members.size}.")
            val invocation = PrakriyaInvocation(kriya, karmaText = members.joinToString(" ") { it.toDisplayText() },
                fullText = kriya.nameSegmented,
                argumentValues = members,
                arguments = members.map { PrakriyaArgument(it.toDisplayText(), value = it,
                    origin = PrakriyaArgumentOrigin.PIPE) })
            val results = executePrakriyaInvocation(invocation, caller.copy(onResult = null), retainResult = false)
            return results.firstOrNull { it !is ExecutionResult.Success } ?: results.lastOrNull()
                ?: ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "प्रक्रिया ${kriya.nameStem} produced no result.")
        }
    }
    private val callCounter = java.util.concurrent.atomic.AtomicLong()
    /** Active procedure calls; recursion has no language-level bound, only the host's. */
    private var callDepth = 0
    private fun callDepthFailure(message: String) = ExecutionResult.Failure(ExecutionError.ACTION_FAILED, message)
    private val programNames = java.util.concurrent.ConcurrentHashMap<String, Set<String>>()

    private fun executeStructuredPipeline(
        pipeline: PvmSentenceSemantics.AttributePipeline,
        context: ExecutionContext,
    ): List<ExecutionResult> = structuredValueExecutor.executePipeline(
        pipeline,
        context.scope,
        context.structStore,
        { name -> context.scope.environment.values[name] ?: vm.runtimeValue(context.sessionKey, name) },
        executeTarget = { target, targetScope, pipedValue ->
            executeInvocationNode(
                target,
                context.copy(
                    scope = targetScope,
                    onResult = null,
                    injectedKarman = InjectedKarmanBinding(PIPE_OPERAND, pipedValue),
                ),
            )
        },
        onResult = context.onResult,
        onSource = { value ->
            pipeline.source?.let { source -> vm.retainActionResult(context.sessionKey,
                dev.panini.vyakaranam.ast.Ukti(source.sourceText, body = source), value, context.speaker,
                context.listener, context.persistSession) }
        },
    )

    private fun List<PvmScriptStatement>.sentenceCount(): Int = sumOf { statement ->
        when (statement) {
            is PvmScriptStatement.Sentence -> 1
            is PvmScriptStatement.PrakriyaDefinition -> statement.body.size
            is PvmScriptStatement.AdhikaraDefinition, is PvmScriptStatement.RangeDefinition -> 0
        }
    }

}
