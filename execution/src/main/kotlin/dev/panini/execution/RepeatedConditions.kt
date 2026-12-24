package dev.panini.execution

import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Conditional
import dev.panini.vyakaranam.ast.ConditionalRelation
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.depthFirst

/**
 * अन्यथा यदि with a test already made above it in the same chain: nothing runs between the two, so when it is
 * reached it has already failed. Only a plain statement with अस्ति is compared, as any other test may act.
 */
internal object RepeatedConditions {
    const val CODE = "REPEATED_CONDITION"

    fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> {
        val programs = statements.flatMap { statement ->
            when (statement) {
                is PvmScriptStatement.Sentence -> listOfNotNull(statement.program)
                is PvmScriptStatement.PrakriyaDefinition -> UnreachableStatements.actions(statement)
                else -> emptyList()
            }
        }
        val found = linkedMapOf<Int, PrakriyaDiagnostic>()
        programs.flatMap { it.depthFirst().toList() }.filterIsInstance<Conditional>().forEach { conditional ->
            val first = tests(conditional) ?: return@forEach
            generateSequence(conditional.alternate as? Conditional) { it.alternate as? Conditional }
                .filter { tests(it) == first }.forEach { repeated ->
                    val span = UnreachableStatements.written(source, repeated.condition) ?: return@forEach
                    found[span.start] = PrakriyaDiagnostic(
                        offset = span.start,
                        length = span.endExclusive - span.start,
                        message = "This condition has already failed above, so its branch never runs.",
                        severity = PrakriyaDiagnosticSeverity.WARNING,
                        code = CODE,
                        offendingText = source.substring(span.start, span.endExclusive),
                    )
                }
        }
        return found.values.toList()
    }

    private fun tests(node: Conditional): List<List<String>>? {
        if (node.relation != ConditionalRelation.HYPOTHETICAL) return null
        return (listOf<ProgramNode>(node.condition) + node.conjuncts).map { test ->
            val sentence = (test as? Invocation)?.vakya as? AkhyataVakya ?: return null
            if (sentence.tinganta.canonicalDhatuIdentity() != CanonicalDhatuIdentity.AS) return null
            sentence.padas.map { it.sourceText.filterNot(Char::isWhitespace) }
        } + if (node.disjunctive) listOf(listOf("वा")) else emptyList()
    }
}
