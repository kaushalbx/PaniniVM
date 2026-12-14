package dev.panini.execution

import dev.panini.core.Vibhakti
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.depthFirst

/**
 * A kṛtya sentence (`फल + सुँ मूल्य + ङि स्था + णिच् + तव्यत् + सुँ`) states what is to be done (3.4.70), not a command
 * for now. The script runs it once, just before the first later sentence that names the place it fills; if none
 * does, it never runs. Both backends read the script through [reorder], so they run it at the same point.
 */
object Deferral {
    const val UNREAD: String = "UNREAD_DEFERRED"

    fun place(statement: PvmScriptStatement): String? {
        ((statement as? PvmScriptStatement.Sentence)?.program as? dev.panini.vyakaranam.ast.Sequence)?.deferredPlace?.let { return it }
        val invocation = (statement as? PvmScriptStatement.Sentence)?.program as? Invocation ?: return null
        if (!invocation.deferred) return null
        return invocation.vakya.padas.filterIsInstance<SubantaPada>()
            .firstOrNull { it.sup.supports(Vibhakti.SAPTAMI) && it.pratipadika is MulaPratipadika }
            ?.let { (it.pratipadika as MulaPratipadika).text }
    }

    private fun names(statement: PvmScriptStatement, place: String): Boolean =
        (statement as? PvmScriptStatement.Sentence)?.program?.depthFirst()?.any { node ->
            node is Invocation && node.vakya.padas.any { ((it as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text == place }
        } == true

    /** The statements with every deferred sentence moved to just before its first reader; unread ones are dropped. */
    fun reorder(statements: List<PvmScriptStatement>): List<PvmScriptStatement> {
        if (statements.none { place(it) != null }) return statements
        val pending = mutableListOf<Pair<PvmScriptStatement, String>>()
        val result = mutableListOf<PvmScriptStatement>()
        statements.forEach { statement ->
            val place = place(statement)
            if (place != null) { pending += statement to place; return@forEach }
            val due = pending.filter { names(statement, it.second) }
            result += due.map { it.first }
            pending -= due.toSet()
            result += statement
        }
        return result
    }

    /** Deferred sentences no later sentence reads: each is a warning, since it never runs. */
    fun unread(statements: List<PvmScriptStatement>): List<PvmScriptStatement> = statements.indices.mapNotNull { index ->
        val place = place(statements[index]) ?: return@mapNotNull null
        statements[index].takeIf { statements.drop(index + 1).none { names(it, place) && place(it) == null } }
    }
}
