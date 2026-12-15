package dev.panini.execution

import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.SamuccitaSubanta
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.WhileLoop
import dev.panini.vyakaranam.ast.grammaticalInvocations

/**
 * A तावत् loop whose body names nothing its condition reads, has no bound and no exit: nothing in it can make the
 * condition change, so once it holds the loop runs until the host's budget stops it. Only a certain case is reported;
 * a body that calls a procedure, reads फल or names any word of the condition is left alone.
 */
internal object UnchangingLoops {
    const val CODE: String = "UNCHANGING_LOOP"

    fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> = statements.flatMap { statement ->
        when (statement) {
            is PvmScriptStatement.Sentence -> listOfNotNull(statement.program)
            is PvmScriptStatement.PrakriyaDefinition -> statement.body.mapNotNull { it.program }
            else -> emptyList()
        }
    }.flatMap { program -> loops(program) }.filter(::unchanging).map { loop ->
        val offset = source.indexOf(loop.sourceText).coerceAtLeast(0)
        PrakriyaDiagnostic(offset, loop.sourceText.length.coerceAtMost(source.length - offset),
            "अस्य चक्रस्य देहः प्रतिबन्धं न परिवर्तयति। (Nothing in this loop's body names what its condition reads, and it has " +
                "no bound or exit, so the condition never changes.)",
            severity = PrakriyaDiagnosticSeverity.WARNING, code = CODE, offendingText = loop.sourceText)
    }

    private fun loops(node: ProgramNode): List<WhileLoop> =
        node.depthFirstNodes().filterIsInstance<WhileLoop>()

    private fun ProgramNode.depthFirstNodes(): List<ProgramNode> {
        val found = mutableListOf<ProgramNode>()
        fun visit(node: ProgramNode) {
            found += node
            when (node) {
                is dev.panini.vyakaranam.ast.Sequence -> node.statements.forEach(::visit)
                is dev.panini.vyakaranam.ast.Conditional -> { visit(node.consequent); node.alternate?.let(::visit) }
                is dev.panini.vyakaranam.ast.Recurrence -> visit(node.body)
                is dev.panini.vyakaranam.ast.RelativeSelection -> visit(node.main)
                is dev.panini.vyakaranam.ast.ForEach -> visit(node.body)
                is dev.panini.vyakaranam.ast.Repeat -> visit(node.body)
                is WhileLoop -> { visit(node.body); node.exhausted?.let(::visit) }
                else -> Unit
            }
        }
        visit(this)
        return found
    }

    private fun keys(padas: List<Pada>): Set<String> = padas.flatMap { pada ->
        when (pada) {
            is SubantaPada -> listOf(pada)
            is SamuccitaSubanta -> pada.members.filterIsInstance<SubantaPada>()
            else -> emptyList()
        }
    }.map { it.pratipadika.referenceKey() }.toSet()

    private fun unchanging(loop: WhileLoop): Boolean {
        if (loop.maximumIterationStems.isNotEmpty() || loop.maximumFrequency != null || loop.maximumBoundaryPadas.isNotEmpty()) return false
        val read = (listOf(loop.condition) + loop.conjuncts).flatMap { keys(it.vakya.padas) }.toSet()
        if (read.isEmpty() || "फल" in read) return false
        val body = loop.body.grammaticalInvocations()
        if (body.isEmpty()) return false
        val text = loop.body.sourceText
        // An exit, a procedure call or input may change what the condition reads in ways not written here.
        if (listOf("स्था + लोट्", "कृ", "कृञ्", "प्रच्छ्").any { it in text }) return false
        return body.none { invocation -> keys(invocation.vakya.padas).any { it in read } }
    }
}
