package dev.panini.execution

import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.RelativeSelection
import dev.panini.vyakaranam.ast.SankhyaPada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.parser.PaniniParser

/**
 * A question asked of a collection, answered by printing:
 * सूच्यां कति पञ्चभ्यः अधिकाः सन्ति, "how many in the list are more than five" (कति is किम् + डति 5.2.41, a saṅkhyā by 1.1.25);
 * सूच्यां कः पञ्चभ्यः न्यूनः अस्ति, "which one is less than five"; के …, "which ones". Each is the यद् … तद् selection
 * (2.3.41) whose तद् is counted or printed.
 */
object Question {
    private val parser = PaniniParser()

    /** The selection that answers [node], or null when it asks nothing. */
    fun selection(node: Invocation): ProgramNode? {
        val padas = node.vakya.padas
        val asked = padas.singleOrNull { kati(it) || kim(it) } ?: return null
        val many = kati(asked) || (asked as SubantaPada).sup.text == "जस्"
        val relative = if (many) "यद् + जस्" else "यद् + सुँ"
        val clause = padas.joinToString(" ") { if (it === asked) relative else it.sourceText }
        val answer = when {
            kati(asked) -> "तद् + शस् गण् + णिच् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ।"
            many -> "तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
            else -> "तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        }
        val selection = runCatching { parser.parse("$clause ${if (many) "तद् + शस्" else "तद् + अम्"} मुद्र् + णिच् + लोट् + सिप् ।").body }.getOrNull()
            as? RelativeSelection ?: return null
        return Divisibility.lower(selection.copy(sourceText = node.sourceText, main = parser.parse(answer).body))
    }

    private fun kati(pada: Pada) = pada is SankhyaPada && pada.stems.map(String::trim) == listOf("किम्", "डति") && pada.sup.text == "जस्"

    private fun kim(pada: Pada) = pada is SubantaPada && (pada.pratipadika as? MulaPratipadika)?.let { it.text == "किम्" && it.vikaras.isEmpty() } == true &&
        pada.sup.text in setOf("सुँ", "जस्")
}
