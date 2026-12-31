package dev.panini.execution

import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Sequence
import dev.panini.vyakaranam.ast.SequenceConnector
import dev.panini.vyakaranam.ast.SequenceResultFlow
import dev.panini.vyakaranam.ast.Ukti

/** Executes ततः sequences and carries typed results between their stages. */
internal class PvmSequenceExecutor {
    fun execute(
        node: Sequence,
        scope: ExecutionScope,
        registry: PrakriyaRegistry,
        sourceFile: String?,
        evaluateWhole: () -> List<ExecutionResult>,
        executeNode: (dev.panini.vyakaranam.ast.ProgramNode) -> List<ExecutionResult>,
        executePipedInvocation: (Invocation, ExecutionScope, InjectedKarmanBinding) -> List<ExecutionResult>,
    ): List<ExecutionResult> {
        if (SequenceConnector.YATTAD in node.connectorKinds) throw PvmSemanticException(ExecutionDiagnostic(
            code = "RELATIVE_STATEMENT",
            message = "यत्तदोः वाक्यम् इदं सामान्यम्, न आज्ञा। (A यः … सः sentence states something in general and gives no command. " +
                "To choose members of a list, name the list in the locative or genitive (2.3.41): सूच्यां ये … तान् ….)",
            offendingText = node.sourceText,
        ))
        if (SequenceConnector.HETU in node.connectorKinds) throw PvmSemanticException(ExecutionDiagnostic(
            code = "RELATIVE_STATEMENT",
            message = "यतः इति हेतुम् आह, न आज्ञाम्। (यतः gives the reason of what is said before it and commands nothing. To act only where something is so, write यदि … तर्हि ….)",
            offendingText = node.sourceText,
        ))
        val independentConnectors = setOf(
            SequenceConnector.SAMUCCAYA,
            SequenceConnector.VIRODHA,
            SequenceConnector.VAKYANTARA,
            SequenceConnector.TADANIM,
        )
        if (node.independentActions ||
            (node.statements.size > 1 && node.connectorKinds.all { it in independentConnectors })) return buildList {
            for ((index, statement) in node.statements.withIndex()) {
                val produced = executeNode(statement)
                addAll(produced)
                if (produced.endsEarly) break
                val broken = brokenProhibition(node, index, executeNode)
                addAll(broken)
                if (broken.endsEarly) break
            }
        }
        val hasNamedStage = try { node.statements.withIndex().any { (index, stage) ->
            stage is Invocation && registry.detectInvocation(
                Ukti(sourceText = stage.sourceText, body = stage), callerSourceFile = sourceFile,
                injectedKarman = if (index > 0 && node.boundaries.getOrNull(index - 1)?.resultFlow ==
                    SequenceResultFlow.PREVIOUS_RESULT)
                    InjectedKarmanBinding(PIPE_OPERAND, null) else null) != null
        } } catch (failure: IllegalArgumentException) {
            return listOf(failure.toFailure("Invalid procedure invocation.", node.sourceText))
        }
        val startsWithImplicitValue = (node.statements.firstOrNull() as? Invocation)?.implicitValue != null
        // Structured stages (for example a conditional after ततः) must be
        // executed from their existing AST. Sending the whole Sequence back
        // through evalParsed re-enters this executor with the same node.
        // A field read (निष्कासनवतः शेषसूचीं गृहाण) names a value that may belong to the current call, which only
        // the staged path's scope sees; the whole-sentence evaluator reads session values alone.
        val hasStructuredStage = node.statements.any { it !is Invocation } ||
            node.statements.any { it is Invocation && (TaddhitaStructEngine.detectAttributeAccess(it.vakya) != null || ValuePhrases.present(it) ||
                PairedPlacement.analyze(it) != PairedPlacement.Analysis.NotPaired || NaturalUpdate.placing(it) != null ||
                it.vakya.padas.indices.any { at -> NestedData.isOwner(it.vakya.padas[at]) && NestedData.isKey(it.vakya.padas.getOrNull(at + 1), emptySet()) }) } ||
            // … ततः फलात् प्रथमे मूल्यं गृहाण: only a stage run on its own finds what फल names.
            node.statements.drop(1).any { it is Invocation && it.vakya.padas.any { pada -> pada is dev.panini.vyakaranam.ast.SubantaPada &&
                pada.sup.affixCandidates == listOf(dev.panini.core.SupAffix.NGASI) && NaturalSemanticNormalizer.isPriorResult(pada) } }
        val hasAnaphor = node.statements.filterIsInstance<Invocation>().any { invocation ->
            invocation.vakya.padas.any { pada -> when (pada) {
                is dev.panini.vyakaranam.ast.SubantaPada -> AnaphoricOperandProjection.agreement(pada) != null
                is dev.panini.vyakaranam.ast.SamuccitaSubanta -> pada.members.filterIsInstance<dev.panini.vyakaranam.ast.SubantaPada>().any { AnaphoricOperandProjection.agreement(it) != null }
                else -> false
            } }
        }
        val hasReturnStage = node.statements.filterIsInstance<Invocation>().any { invocation ->
            if (scope.procedureBindings?.hasProcedureOwner == true && ProcedureResultStatement.analyze(invocation,
                    roleShadowed = scope.procedureBindings.isDeclaredInProcedure("फल"))
                    is ProcedureResultStatement.Analysis.Resolved) return@any true
            val head = invocation.vakya.padas.filterIsInstance<dev.panini.vyakaranam.ast.TingantaPada>().singleOrNull()
            val root = head?.let(dev.panini.execution.binding.DhatuCache::resolve)
            val features = head?.let { GrammaticalFeatures(it.upasargas.toSet(), it.dhatu.sanadiPratyayas.toSet(),
                lakara = it.lakara) }
            root?.operations?.any { it.controlSignal == ExecutionControlSignal.RETURN_PROCEDURE &&
                features != null && it.trigger.matches(features) } == true
        }
        // क्त्वा/ल्यप् lowering has already established explicit prior completion.
        // Execute those AST stages directly even when they need no result injection.
        val hasPriorAction = node.connectorKinds.any { it == SequenceConnector.PURVAKALA }
        // Standing prohibitions are checked between the stages, so the stages are run one at a time.
        if (node.stageChecks.isEmpty() && (node.statements.size < 2 ||
            node.connectorKinds.any { it !in setOf(SequenceConnector.ANANTARYA, SequenceConnector.PURVAKALA) } ||
            (!hasPriorAction && !hasNamedStage && !startsWithImplicitValue && !hasAnaphor && !hasReturnStage && !hasStructuredStage))
        ) return evaluateWhole()

        val results = mutableListOf<ExecutionResult>()
        var stageResults = executeNode(node.statements.first())
        results += stageResults
        fun resultValue(produced: List<ExecutionResult>): SanskritValue? =
            produced.filterIsInstance<ExecutionResult.Success>().lastOrNull()?.let {
                it.typedValue ?: SanskritValue.of(it.value)
            }
        var pipedValue = resultValue(stageResults)
        for ((index, stage) in node.statements.drop(1).withIndex()) {
            if (stageResults.endsEarly) break
            val broken = brokenProhibition(node, index, executeNode)
            results += broken
            if (broken.endsEarly) return results
            val invocation = stage as? Invocation
            // अङ्कं द्वाभ्यां वर्धय writes the object it changes, so it takes no second one from the stage before.
            stageResults = if (invocation != null && pipedValue != null && NaturalUpdate.placing(invocation) == null &&
                NestedData.change(invocation, emptySet()) == null && NestedData.placing(invocation, emptySet()) == null &&
                node.boundaries.getOrNull(index)?.resultFlow == SequenceResultFlow.PREVIOUS_RESULT) {
                val stageScope = scope.copy(
                    environment = scope.environment.mergedWith(
                        ValueEnvironment(mapOf(PIPE_OPERAND to requireNotNull(pipedValue))),
                    ),
                )
                executePipedInvocation(invocation, stageScope, InjectedKarmanBinding(PIPE_OPERAND, pipedValue))
            } else executeNode(stage)
            results += stageResults
            pipedValue = resultValue(stageResults)
        }
        if (!stageResults.endsEarly) results += brokenProhibition(node, node.statements.lastIndex, executeNode)
        return results
    }

    /** मा … भूत् after stage [index]: the failure of the first prohibition it broke; one that holds gives nothing. */
    private fun brokenProhibition(
        node: Sequence,
        index: Int,
        executeNode: (dev.panini.vyakaranam.ast.ProgramNode) -> List<ExecutionResult>,
    ): List<ExecutionResult> = buildList {
        for (check in node.stageChecks[index].orEmpty()) {
            val produced = executeNode(check)
            // What a यदा यदा rule did is kept; a prohibition that holds says nothing.
            if (check !is Invocation || produced.endsEarly) addAll(produced)
            if (produced.endsEarly) return@buildList
        }
    }
}
