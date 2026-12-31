package dev.panini.execution.binding

import dev.panini.analysis.FrameKarakaResolution
import dev.panini.vyakaranam.parser.PaniniParser
import kotlin.test.Test
import kotlin.test.assertEquals

/** The sentences of the Kāśikā on case and relation: kashika_sentences.txt. */
class KashikaSentencesTest {
    private val rows = checkNotNull(javaClass.getResource("/kashika_sentences.txt")).readText().lines().map(String::trim).filter { it.isNotEmpty() && !it.startsWith("#") }

    private fun read(row: String): String? {
        val (_, sentence, word, asked, note) = row.split("|")
        val relation = runCatching { VyakaranamExecutionAdapter.analyzeGrammar(PaniniParser().parse("$sentence ।"))!!.frames.last().let { it.relations + it.nominalKarakas.map { own -> own.relation } }.first { it.participant.pada.sourceText == word } }
            .getOrElse { return "$row => $it" }
        val karaka = (relation.resolution as? FrameKarakaResolution.Resolved)?.karaka?.name
        val right = karaka == asked || relation.evidence.any { it.applied && it.sutra == asked && note in it.reason }
        return "$row => $karaka ${relation.evidence.filter { it.applied }.map { it.sutra + " " + it.reason }}".takeUnless { right }
    }

    @Test fun `each word has the relation the Kashika gives it`() {
        val wrong = rows.mapNotNull(::read)
        System.getenv("PANINI_FORM_REPORT")?.let { java.io.File("$it/kashika-sentences.txt").writeText(wrong.joinToString("\n")) }
        assertEquals("", wrong.joinToString("\n"), "${rows.size - wrong.size} of ${rows.size}")
    }
}
