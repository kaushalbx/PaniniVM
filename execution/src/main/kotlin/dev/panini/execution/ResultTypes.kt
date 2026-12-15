package dev.panini.execution

import dev.panini.core.Karaka
import dev.panini.core.Vibhakti
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.DhatuCache
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.Conditional
import dev.panini.vyakaranam.ast.ForEach
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.Recurrence
import dev.panini.vyakaranam.ast.RelativeSelection
import dev.panini.vyakaranam.ast.Repeat
import dev.panini.vyakaranam.ast.Sequence
import dev.panini.vyakaranam.ast.SequenceResultFlow
import dev.panini.vyakaranam.ast.SupBearingPada
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.WhileLoop

/**
 * Results that cannot fit what takes them: a ततः stage none of whose operations accepts the value before it, and a
 * procedure that returns a value of another type than it declares. Each branch of a यदि is considered by itself.
 *
 * Only certain types count: a returned literal, or a verb all of whose matching operations return one type. A bare word may
 * name a value and a verb may call a procedure, so neither has a known type.
 */
internal class ResultTypes private constructor(
    private val source: String,
    private val procedures: List<PvmScriptStatement.PrakriyaDefinition>,
) {
    private val found = linkedMapOf<Int, PrakriyaDiagnostic>()

    private fun check(statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> {
        statements.filterIsInstance<PvmScriptStatement.Sentence>().mapNotNull { it.program }.forEach(::pipelines)
        procedures.forEach { definition ->
            val actions = UnreachableStatements.actions(definition)
            actions.forEach(::pipelines)
            if (UnreachableStatements.resultShadowed(definition)) return@forEach
            val declared = runCatching {
                PrakriyaSignatureCompiler.compile(definition.body, definition.prakriya.declaredResult,
                    definition.prakriya.resultPredicate).resultType
            }.getOrNull() ?: return@forEach
            actions.forEach { returns(it, definition, declared) }
        }
        return found.values.toList()
    }

    /** Every ततः in [node] whose stage cannot take the result before it. */
    private fun pipelines(node: ProgramNode) {
        if (node is Sequence) node.statements.zipWithNext().forEachIndexed { index, (before, after) ->
            if (node.boundaries.getOrNull(index)?.resultFlow == SequenceResultFlow.PREVIOUS_RESULT && after is Invocation)
                produced(before).firstOrNull { !accepts(after, it) }?.let { type ->
                    report(after, "PIPELINE_TYPE_MISMATCH", "This action cannot take the ${type.shown()} before ततः.")
                }
        }
        inner(node).forEach(::pipelines)
    }

    private fun returns(node: ProgramNode, definition: PvmScriptStatement.PrakriyaDefinition, declared: PrakriyaValueType) {
        val value = (node as? Invocation)?.let { ProcedureResultStatement.analyze(it) as? ProcedureResultStatement.Analysis.Resolved }
            ?.relation?.value?.let(::literal)
        if (value != null && !PrakriyaValueClassifier.accepts(declared, value)) report(node, "RESULT_TYPE_MISMATCH",
            "'${definition.prakriya.nameIdentity}' declares ${declared.sanskritName}, but this returns " +
                "${PrakriyaValueClassifier.classifyValue(value).sanskritName}.")
        inner(node).forEach { returns(it, definition, declared) }
    }

    /** What a node runs, without the conditions it tests. */
    private fun inner(node: ProgramNode): List<ProgramNode> = when (node) {
        is Sequence -> node.statements
        is Conditional -> listOfNotNull(node.consequent, node.alternate)
        is Recurrence -> listOf(node.body)
        is RelativeSelection -> listOf(node.main)
        is ForEach -> listOf(node.body)
        is Repeat -> listOf(node.body)
        is WhileLoop -> listOfNotNull(node.body, node.exhausted)
        else -> emptyList()
    }

    /** The result types a node is certain to have, one for each branch whose type is known. */
    private fun produced(node: ProgramNode): Set<OperationValueType> = when (node) {
        is Sequence -> produced(node.statements.last())
        is Conditional -> inner(node).flatMapTo(mutableSetOf(), ::produced)
        is Invocation -> setOfNotNull(verbResult(node))
        else -> emptySet()
    }

    /** A badly written literal is reported elsewhere. */
    private fun literal(pada: Pada): SanskritValue? = runCatching { NominalValueAnalysis.literalValue(pada) }.getOrNull()

    private fun verbResult(node: Invocation): OperationValueType? {
        val operations = operations(node) ?: return null
        return operations.map { it.semanticResultConstraint().valueType }.distinct().singleOrNull()
    }

    private fun accepts(stage: Invocation, type: OperationValueType): Boolean {
        if (!takesResult(stage)) return true
        val operations = operations(stage) ?: return true
        return operations.any { operation ->
            val object_ = operation.signature.requirements.singleOrNull { it.karaka == Karaka.KARMAN }
            object_?.valueType?.admits(type) ?: true
        }
    }

    /** Whether the result fills the stage's object: none is written, or one stands open beside it (ततः द्वे च योजय). */
    private fun takesResult(stage: Invocation): Boolean {
        val padas = stage.vakya.padas
        if (padas.any { it !is TingantaPada && it !is AvyayaPada && it !is SupBearingPada }) return false
        val objects = padas.filterIsInstance<SupBearingPada>().count { it.sup.supports(Vibhakti.DVITIYA) }
        return objects == 0 || objects == 1 && padas.any { it is AvyayaPada && it.form == "च" }
    }

    /** The operations the written verb may run, or null when that is not certain. */
    private fun operations(node: Invocation): List<DhatuOperation>? {
        val verb = (node.vakya as? AkhyataVakya)?.tinganta ?: return null
        if (verb.canonicalDhatuIdentity() == CanonicalDhatuIdentity.AS) return null
        if (procedures.any { it.nameSegmented.startsWith(verb.dhatu.mulaDhatu) }) return null
        val dhatu = DhatuCache.resolve(verb) ?: return null
        val features = GrammaticalFeatures(verb.upasargas.toSet(), verb.dhatu.sanadiPratyayas.toSet(), lakara = verb.lakara)
        // An avyaya may select an operation, so none is ruled out by one.
        return dhatu.operations.filter {
            it.trigger.copy(requiredAvyayas = emptySet(), forbiddenAvyayas = emptySet()).matches(features)
        }.takeIf { it.isNotEmpty() }
    }

    private fun OperationValueType.shown(): String = when (this) {
        OperationValueType.BOOLEAN -> "truth value"
        OperationValueType.COLLECTION -> "list"
        OperationValueType.TEXT -> "word"
        OperationValueType.ORDINAL -> "ordinal"
        else -> "number"
    }

    private fun report(node: ProgramNode, code: String, message: String) {
        val span = UnreachableStatements.written(source, node) ?: return
        found.getOrPut(span.start) {
            PrakriyaDiagnostic(
                offset = span.start,
                length = span.endExclusive - span.start,
                message = message,
                severity = PrakriyaDiagnosticSeverity.WARNING,
                code = code,
                offendingText = source.substring(span.start, span.endExclusive),
            )
        }
    }

    companion object {
        fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> =
            ResultTypes(source, statements.filterIsInstance<PvmScriptStatement.PrakriyaDefinition>()).check(statements)
    }
}
