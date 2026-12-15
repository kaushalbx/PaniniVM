package dev.panini.execution

import dev.panini.vyakaranam.ast.Conditional
import dev.panini.vyakaranam.ast.ForEach
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.Recurrence
import dev.panini.vyakaranam.ast.RelativeSelection
import dev.panini.vyakaranam.ast.Repeat
import dev.panini.vyakaranam.ast.Sequence
import dev.panini.vyakaranam.ast.WhileLoop

/** The editor's report of the retired loop exit वि + स्था + लोट् + सिप्, with the fix that removes वि (guide §16.1). */
internal object RetiredLoopExits {
    fun analyze(statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> = statements.flatMap { statement ->
        when (statement) {
            is PvmScriptStatement.Sentence -> listOfNotNull(statement.program)
            is PvmScriptStatement.PrakriyaDefinition -> statement.body.mapNotNull { it.program }
            else -> emptyList()
        }
    }.flatMap(::found)

    private fun found(node: ProgramNode): List<PrakriyaDiagnostic> = when (node) {
        is Invocation -> listOfNotNull(NaturalLoopStop.retiredDiagnostic(node)?.let { diagnostic ->
            val span = diagnostic.span ?: return@let null
            PrakriyaDiagnostic(span.start, span.endExclusive - span.start, diagnostic.message, code = diagnostic.code,
                offendingText = diagnostic.offendingText, corrections = diagnostic.corrections)
        })
        is Sequence -> node.statements.flatMap(::found)
        is Conditional -> found(node.consequent) + (node.alternate?.let(::found) ?: emptyList())
        is Recurrence -> found(node.body)
        is RelativeSelection -> found(node.main)
        is ForEach -> found(node.body)
        is Repeat -> found(node.body)
        is WhileLoop -> found(node.body) + (node.exhausted?.let(::found) ?: emptyList())
        else -> emptyList()
    }
}
