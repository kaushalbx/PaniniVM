package dev.panini.execution

import dev.panini.vyakaranam.ast.Conditional
import dev.panini.vyakaranam.ast.ConditionalRelation
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.Sequence

/**
 * A procedure that declares a result (सङ्ख्यां जनयति) but ends in a यदि without अन्यथा. When the condition fails the
 * result is असत्यम्, the condition's own value, which no declared type accepts, so that call is sure to fail.
 */
internal object MissingResults {
    const val CODE = "RESULT_MAY_BE_MISSING"

    fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> =
        statements.filterIsInstance<PvmScriptStatement.PrakriyaDefinition>().mapNotNull { definition ->
            val signature = runCatching {
                PrakriyaSignatureCompiler.compile(definition.body, definition.prakriya.declaredResult,
                    definition.prakriya.resultPredicate)
            }.getOrNull() ?: return@mapNotNull null
            if (signature.resultType == null && signature.resultSchema == null) return@mapNotNull null
            val last = UnreachableStatements.actions(definition).lastOrNull() ?: return@mapNotNull null
            if (!mayEndWithoutValue(last)) return@mapNotNull null
            val span = UnreachableStatements.written(source, last) ?: return@mapNotNull null
            PrakriyaDiagnostic(
                offset = span.start,
                length = span.endExclusive - span.start,
                message = "'${definition.prakriya.nameIdentity}' declares a result, but when this condition fails it " +
                    "produces none; add अन्यथा with a value.",
                severity = PrakriyaDiagnosticSeverity.WARNING,
                code = CODE,
                offendingText = source.substring(span.start, span.endExclusive),
            )
        }

    private fun mayEndWithoutValue(node: ProgramNode): Boolean = when (node) {
        is Sequence -> mayEndWithoutValue(node.statements.last())
        is Conditional -> {
            val alternate = node.alternate
            node.relation != ConditionalRelation.FALLBACK &&
                (alternate == null || mayEndWithoutValue(alternate) || mayEndWithoutValue(node.consequent))
        }
        else -> false
    }
}
