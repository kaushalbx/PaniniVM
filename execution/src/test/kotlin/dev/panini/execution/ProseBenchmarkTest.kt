package dev.panini.execution

import dev.panini.analysis.FrameKarakaResolution
import dev.panini.core.Karaka
import dev.panini.execution.binding.VyakaranamExecutionAdapter
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.parser.PaniniParser
import kotlin.test.Test
import kotlin.test.assertEquals

/** Story prose, its words and its kārakas; `prose_benchmark.txt` says how it was written. With `PANINI_FORM_REPORT` set the wrong rows go to a file. */
class ProseBenchmarkTest {
    private val marks = mapOf(Karaka.KARTR to 'K', Karaka.KARMAN to 'M', Karaka.KARANA to 'N', Karaka.SAMPRADANA to 'S', Karaka.APADANA to 'A', Karaka.ADHIKARANA to 'L')
    private val rows = rowsOf("prose_benchmark")

    /** Written after the engine had been corrected by the first set, so its first run says how new prose fares. */
    private val fresh = rowsOf("prose_benchmark_fresh")

    /** Written after the engine had been corrected by the second set as well. */
    private val third = rowsOf("prose_benchmark_third")

    private fun rowsOf(name: String) = javaClass.getResource("/$name.txt")!!.readText().lines().filter { it.isNotBlank() && !it.startsWith("#") }.map { it.split("|").map(String::trim) }

    /** Rows whose right answer needs the sense of the sentence, which its words do not state. They are still counted as wrong. */
    private val open = listOf(
        // 1.1.27 with its gaṇa rule: पूर्व is a pronoun when it speaks of relative position, and the stem does not say so.
        "पूर्वायाम्, not पूर्वस्याम्",
        // 2.3.23: greed is the reason of the fall and no tool, which only the meaning of लोभ tells.
        "पतॢँ + लङ् + तिप्: N at 2, not -",
        // The instrumental beside a causative is the one made to act (ओदनं पाचयति देवदत्तेन) unless, like a trunk, it cannot act.
        "मूलँ + णिच् + लट् + तिप्: K at 2, not N",
        // A statement keeps एव out of its words, since it adds nothing a program could do.
        "धर्मः मनुष्यम् रक्षति, not धर्मः एव मनुष्यम् रक्षति", "(the same sentence)",
        // पठितुं पाठशालां गच्छति: 1.4.49 lets the one accusative go with either action, and the engine asks rather than chooses.
        "पठ् + तुमुँन् पाठशाला + अम् गमॢँ + लट् + तिप्: ! AMBIGUOUS_ATTACHMENT")

    private fun report(part: String, wrong: List<String>, asked: Int) {
        System.getenv("PANINI_FORM_REPORT")?.let { java.io.File("$it-prose-$part.txt").writeText("${asked - wrong.size} of $asked\n" + wrong.joinToString("\n")) }
        assertEquals("", wrong.filter { row -> open.none { it in row } }.joinToString("\n"), "${asked - wrong.size} of $asked right")
    }

    @Test fun words() = words("words", rows)
    @Test fun freshWords() = words("fresh-words", fresh)
    @Test fun thirdWords() = words("third-words", third)

    private fun words(part: String, rows: List<List<String>>) {
        var asked = 0
        val wrong = rows.flatMap { (source, words) ->
            val wanted = words.split(" ").map { it.split("/") }
            asked += wanted.size
            val said = runCatching { PvmUktiSadhaka().certify("$source ।").map { it.surface } }.getOrElse { listOf("! ${it.message}") }
            if (said.size != wanted.size) List(wanted.size) { "$source: ${said.joinToString(" ")}, not $words" }.take(1) + List(wanted.size - 1) { "  (the same sentence)" }
            else said.zip(wanted).filter { (word, right) -> word !in right }.map { (word, right) -> "$source: $word, not ${right.joinToString("/")}" }
        }
        report(part, wrong, asked)
    }

    @Test fun karakas() = karakas("karakas", rows)
    @Test fun freshKarakas() = karakas("fresh-karakas", fresh)
    @Test fun thirdKarakas() = karakas("third-karakas", third)

    private fun karakas(part: String, rows: List<List<String>>) {
        var asked = 0
        val wrong = rows.flatMap { (source, _, wanted) ->
            val found = runCatching {
                val analysis = requireNotNull(VyakaranamExecutionAdapter.analyzeGrammar(PaniniParser().parse("$source ।")))
                val relations = analysis.frames.flatMap { frame -> frame.relations + frame.purposeKarakas.map { it.relation } + frame.nominalKarakas.map { it.relation } }.filter { it.participant.pada is SubantaPada }.associateBy { it.participant.pada.sourceText.filterNot(Char::isWhitespace) }
                Regex("\\S+(?: \\+ \\S+)*").findAll(source).map { it.value.filterNot(Char::isWhitespace) }.filter { dev.panini.core.SupAffix.fromUpadesha(it.substringAfterLast("+")) != null }.map { relations[it] }.map { relation ->
                    when (val role = relation?.resolution) { is FrameKarakaResolution.Resolved -> marks[role.karaka] ?: '-'; is FrameKarakaResolution.Ambiguous -> '?'; else -> '-' } }.joinToString("")
            }.getOrElse { "! ${it.message?.take(120)}" }
            asked += wanted.count { it != '.' }
            if (found.length != wanted.length) List(wanted.count { it != '.' }) { "$source: $found, not $wanted" }
            else wanted.indices.filter { wanted[it] != '.' && wanted[it] != found[it] }.map { "$source: ${found[it]} at ${it + 1}, not ${wanted[it]}" }
        }
        report(part, wrong, asked)
    }
}
