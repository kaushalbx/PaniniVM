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

    /** Written after the engine had been corrected by the third set. */
    private val fourth = rowsOf("prose_benchmark_fourth")

    /** Of another kind: the prose of the śāstras and talk between teacher and pupil. */
    private val fifth = rowsOf("prose_benchmark_fifth")

    /** Everyday matter: the field, the market, the road, the seasons, the house. */
    private val sixth = rowsOf("prose_benchmark_sixth")

    /** Letters, and one longer story told through. */
    private val seventh = rowsOf("prose_benchmark_seventh")

    /** Verse, and the technical books. */
    private val eighth = rowsOf("prose_benchmark_eighth")

    /** The court, the kitchen, the road, the stage and the school, with verbs made of nouns. */
    private val ninth = rowsOf("prose_benchmark_ninth")

    /** Four longer passages, told through with their pronouns, relative clauses and absolutives. */
    private val tenth = rowsOf("prose_benchmark_tenth")

    private fun rowsOf(name: String) = javaClass.getResource("/$name.txt")!!.readText().lines().filter { it.isNotBlank() && !it.startsWith("#") }.map { it.split("|").map(String::trim) }

    /** Rows whose right answer needs the sense of the sentence, which its words do not state. They are still counted as wrong. */
    private val open = listOf(
        // विद्यां लब्धुम् आगताः: the one accusative again; गजैः शशकाः हताः: the doer or the means again.
        "डुलभँष् + तुमुँन् आङ् + गमॢँ + क्त + जस्: ! AMBIGUOUS_ATTACHMENT", "शशक + जस् हनँ + क्त + जस्: ? at 2",
        // पुत्रम् इव: a program has no use for a likeness that gives no measure, so इव is refused (§19.4)
        "पुत्र + अम् इव पालँ + णिच् + लङ् + तिप्",
        // पठन् बालकः मातुः वचनं न शृणोति, त्वां द्रष्टुम् आगतः: 1.4.49 lets the one accusative go with either action, and the engine asks rather than chooses.
        "श्रु + लट् + तिप्: ! AMBIGUOUS_ATTACHMENT", "आङ् + गमॢँ + क्त + सुँ: ! AMBIGUOUS_ATTACHMENT",
        // नौभिः वस्त्राणि आनीयन्ताम्: a passive does not say whether its one instrumental is the doer or the means, and for a tool the engine leaves both.
        "आङ् + नी + यक् + लोट् + झ: ? at 1",
        // The same choice where the engine takes the doer: क्षीरेण सिक्तम्, गुणनेन लभ्यते, छायया ज्ञायते, ताम्रेण निर्मीयते. That milk or copper does nothing itself is known of the world and not from the words; करण after the word says it.
        "शुषँ + लट् + तिप्: K at 1, not N", "लभ् + यक् + लट् + त: K at 5, not N", "ज्ञा + यक् + लट् + त: K at 1, not N", "निस् + माङ् + यक् + लट् + त: K at 1, not N")

    private fun report(part: String, wrong: List<String>, asked: Int) {
        System.getenv("PANINI_FORM_REPORT")?.let { java.io.File("$it-prose-$part.txt").writeText("${asked - wrong.size} of $asked\n" + wrong.joinToString("\n")) }
        assertEquals("", wrong.filter { row -> open.none { it in row } }.joinToString("\n"), "${asked - wrong.size} of $asked right")
    }

    @Test fun words() = words("words", rows)
    @Test fun freshWords() = words("fresh-words", fresh)
    @Test fun thirdWords() = words("third-words", third)

    @Test fun fourthWords() = words("fourth-words", fourth)
    @Test fun fifthWords() = words("fifth-words", fifth)
    @Test fun sixthWords() = words("sixth-words", sixth)
    @Test fun seventhWords() = words("seventh-words", seventh)
    @Test fun eighthWords() = words("eighth-words", eighth)
    @Test fun ninthWords() = words("ninth-words", ninth)
    @Test fun tenthWords() = words("tenth-words", tenth)

    private fun words(part: String, rows: List<List<String>>) {
        var asked = 0
        val wrong = rows.flatMap { (source, words) ->
            val wanted = words.split(" ").map { it.split("/") }
            asked += wanted.size
            val said = runCatching { PvmUktiSadhaka().certify("$source ।").map { it.surface } }.getOrElse { listOf("! ${it.message}") }
            if (said.size != wanted.size) List(wanted.size) { "$source: ${said.joinToString(" ")}, not $words" }.take(1) + List(wanted.size - 1) { "  (the same sentence: $source)" }
            else said.zip(wanted).filter { (word, right) -> word !in right }.map { (word, right) -> "$source: $word, not ${right.joinToString("/")}" }
        }
        report(part, wrong, asked)
    }

    @Test fun karakas() = karakas("karakas", rows)
    @Test fun freshKarakas() = karakas("fresh-karakas", fresh)
    @Test fun thirdKarakas() = karakas("third-karakas", third)

    @Test fun fourthKarakas() = karakas("fourth-karakas", fourth)
    @Test fun fifthKarakas() = karakas("fifth-karakas", fifth)
    @Test fun sixthKarakas() = karakas("sixth-karakas", sixth)
    @Test fun seventhKarakas() = karakas("seventh-karakas", seventh)
    @Test fun eighthKarakas() = karakas("eighth-karakas", eighth)
    @Test fun ninthKarakas() = karakas("ninth-karakas", ninth)
    @Test fun tenthKarakas() = karakas("tenth-karakas", tenth)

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
