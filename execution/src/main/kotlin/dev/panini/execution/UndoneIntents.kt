package dev.panini.execution

import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.grammaticalInvocations

/**
 * A wish stated with सन् in लट् (योजयिषति, §19.7) that no later sentence carries out. The wish is fulfilled by the same action written
 * without सन् as a command (लोट् or लिङ्): the same root, upasargas and other sanādi affixes. Only the top level is examined, in order.
 */
internal object UndoneIntents {
    const val CODE = "INTENT_NOT_DONE"

    private data class Action(val root: String, val upasargas: List<String>, val sanadi: List<String>)

    private fun action(verb: TingantaPada, dropSan: Boolean) = Action(verb.dhatu.mulaDhatu, verb.upasargas,
        if (dropSan) verb.dhatu.sanadiPratyayas.dropLast(1) else verb.dhatu.sanadiPratyayas)

    fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> {
        val script = statements.filterIsInstance<PvmScriptStatement.Sentence>().flatMap { it.program?.grammaticalInvocations().orEmpty() }
        fun verb(invocation: Invocation) = (invocation.vakya as? AkhyataVakya)?.tinganta
        return script.withIndex().filter { it.value.intent }.mapNotNull { (index, intent) ->
            val wished = action(verb(intent) ?: return@mapNotNull null, dropSan = true)
            val done = script.drop(index + 1).any { later ->
                val v = verb(later) ?: return@any false
                !later.intent && v.lakara in setOf(dev.panini.core.Lakara.LOT, dev.panini.core.Lakara.LING) && action(v, dropSan = false) == wished
            }
            if (done) return@mapNotNull null
            val spans = intent.vakya.padas.mapNotNull { (it as? dev.panini.vyakaranam.ast.SourceLocatedNode)?.sourceSpan }
            val start = spans.minOfOrNull { it.start } ?: return@mapNotNull null
            val end = spans.maxOf { it.endExclusive }
            PrakriyaDiagnostic(offset = start, length = end - start,
                message = "इष्टा क्रिया न कृता। (This wish is never carried out: no later sentence does the action in लोट् or लिङ्.)",
                severity = PrakriyaDiagnosticSeverity.WARNING, code = CODE, offendingText = source.substring(start, end))
        }
    }
}
