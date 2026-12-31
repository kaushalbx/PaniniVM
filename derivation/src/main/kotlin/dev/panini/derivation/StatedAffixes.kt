package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.KrtAffixSutra
import dev.panini.ashtadhyayi.TaddhitaAffixSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import java.util.concurrent.ConcurrentHashMap

/** A stem made with a stated affix: the sūtra that gives the affix to that stem or root, and the sense it gives it in. */
data class StatedWord(val stem: String, val affix: String, val sutra: String, val sense: DerivationalMeaning, val derivation: DerivationResult,
    /** What else the sūtra asks to be meant, where it gives the affix only so: a craftsman for ष्वुन् in नर्तक (3.1.145). */
    val meant: DerivationalEnvironment? = null,
    /** What the sense is called where it is none of [DerivationalMeaning], and the genders of the word where the sūtras give them: for the words of [UnadiWords]. */
    val senseName: String? = null, val lingas: Set<dev.panini.core.Linga> = emptySet())

/**
 * Words of which the writer states the stem and the affix, and not the sense: गर्ग + यञ्, अश्व + ठक्, कुम्भ-डुकृञ् + अण्. Every sūtra that teaches the affix is
 * asked in its own senses, and a word is given only where that sūtra, with all the others in force, does put the affix there. No sūtra, no word.
 */
object StatedAffixes {
    private val taddhitaRules by lazy { Ashtadhyayi.executableSutras.filterIsInstance<TaddhitaAffixSutra>() }
    private val rulesOf by lazy { DerivationalMeaning.entries.associateWith { sense -> taddhitaRules.filter { sense in it.senses } } }
    private const val SIDE_BY_SIDE = 16
    private val krtRules by lazy { Ashtadhyayi.executableSutras.filterIsInstance<KrtAffixSutra>() }
    private val taddhitas = ConcurrentHashMap<List<Any?>, List<StatedWord>>()
    private val krts = ConcurrentHashMap<List<Any?>, List<StatedWord>>()

    /** ठञ् is written alike everywhere, but णिनि, इनि and मतुप् also without their nasal vowel. */
    private fun plain(affix: String) = affix.replace("ँ", "")

    /**
     * The words of [stem] with [affix], one for each form and sūtra. [making] holds the affixes the stem itself was made with (टाप् in विनता, 4.1.120).
     * [stated] keeps only the senses the speaker states, where any are stated. [said] is what is known of the stem itself: that it is a feminine, and which (6.3.35 ff.).
     */
    fun taddhita(stem: String, affix: String, making: Set<String> = emptySet(), stated: Set<DerivationalMeaning>? = null, said: Set<DerivationalEnvironment> = emptySet()): List<StatedWord> =
        taddhitas.getOrPut(listOf(stem, plain(affix), making, stated, said)) { made(stem, plain(affix), making, stated, said) }

    /** For each taddhita that some sūtra gives to [stem], the first word made with it. [onEach] is called before each derivation, so that a caller may stop. */
    fun taddhitasOf(stem: String, making: Set<String> = emptySet(), onEach: () -> Unit = {}): List<StatedWord> = taddhitas.getOrPut(listOf(stem, null, making)) {
        val found = linkedMapOf<String, StatedWord>()
        // Some senses at a time are worked out beside each other; what they give is still taken in the order of the senses.
        for (senses in DerivationalMeaning.entries.chunked(SIDE_BY_SIDE)) {
            onEach()
            senses.parallelStream().map { sense ->
                val state = state(stem, sense, null, making)
                val named = rulesOf[sense].orEmpty().filter { it.matches(state) }
                if (named.all { rule -> rule.affixes.all { plain(it) in found } } && otherRules.none { it.takes(state) }) emptyList() else words(stem, null, sense, null, making)
            }.toList().flatten().forEach { found.putIfAbsent(plain(it.affix), it) }
        }
        found.values.toList()
    }

    private fun state(stem: String, sense: DerivationalMeaning, meant: DerivationalEnvironment?, making: Set<String>, said: Set<DerivationalEnvironment> = emptySet()) =
        TaddhitaDerivationRequest(stem, sense, said + setOfNotNull(meant), making).initialState()

    private fun DerivationSutra.takes(state: DerivationState) = runCatching { matches(state) }.getOrDefault(false)

    /** The sūtras of 4.1.83–5.4.67 that are written each in its own way and not as a [TaddhitaAffixSutra]: गर्गादिभ्यो यञ्, अत इञ्. */
    private val otherRules by lazy { Ashtadhyayi.executableSutras.filterIsInstance<Sutra<*, *>>().filter { it.kramaValue in 410083..540067 && it.action == SutraAction.PRATYAYA_SELECTION && it is DerivationSutra && it !is TaddhitaAffixSutra }
        .map { it as DerivationSutra } }

    /** The Vedic words are left out: a program that means them has no way to say so. */
    private val conditions = DerivationalEnvironment.entries.filterNot { it.name.startsWith("CHANDAS") || it.name.startsWith("MANTRA") }

    private fun made(stem: String, affix: String, making: Set<String>, stated: Set<DerivationalMeaning>?, said: Set<DerivationalEnvironment>): List<StatedWord> {
        val rules = taddhitaRules.filter { it.affixes.any { given -> plain(given) == affix } }.flatMap { rule -> rule.senses.filter { stated == null || it in stated }.map { it to rule } }
        fun senses(meant: DerivationalEnvironment?) = rules.filter { (sense, rule) -> rule.matches(state(stem, sense, meant, making, said)) }.map { it.first }
        val others = (stated ?: DerivationalMeaning.entries).filter { sense -> state(stem, sense, null, making, said).let { state -> otherRules.any { it.takes(state) } } }
        val words = (senses(null) + others).distinct().flatMap { words(stem, affix, it, null, making, said) }
            // The sūtra gives the affix only when something more is meant.
            .ifEmpty { conditions.asSequence().map { meant -> senses(meant).distinct().flatMap { words(stem, affix, it, meant, making, said) } }.firstOrNull { it.isNotEmpty() }.orEmpty() }
        // 4.1.105 is taught under तस्यापत्यम् and under गोत्रे (4.1.98); the narrower sense is the one it gives the word.
        return words.sortedBy { it.sense == DerivationalMeaning.APATYA && words.any { other -> other.sutra == it.sutra && other.sense == DerivationalMeaning.GOTRA } }
            .distinctBy { Triple(it.stem, it.affix, it.sutra) }
    }

    private fun words(stem: String, affix: String?, sense: DerivationalMeaning, meant: DerivationalEnvironment?, making: Set<String>, said: Set<DerivationalEnvironment> = emptySet()): List<StatedWord> {
        val engine = TaddhitaEngine()
        return runCatching { engine.deriveAll(TaddhitaDerivationRequest(stem, sense, said + setOfNotNull(meant), making)) }.getOrDefault(emptyList()).mapNotNull { result ->
            val given = result.applications.firstNotNullOfOrNull { step -> step.after.terms.firstOrNull { it.kind == TermKind.PRATYAYA && it.createdBySutra == step.sutra } } ?: return@mapNotNull null
            val upadesha = given.upadesha ?: return@mapNotNull null
            if (affix != null && plain(upadesha) != affix) null else StatedWord(result.final.surface, upadesha, requireNotNull(given.createdBySutra), sense, result, meant)
        }
    }

    /** The number and words of each sūtra that teaches [affix]. */
    fun teaching(affix: String): List<Pair<String, String>> = (taddhitaRules.filter { rule -> rule.affixes.any { plain(it) == plain(affix) } }.map { it.sutra to it.text } +
        krtRules.filter { rule -> rule.affixes.any { plain(it) == plain(affix) } }.map { it.sutra to it.text })

    /** For each kṛt affix that some sūtra of 3.1–3.3 gives to the root, by its name or by its upapada, the first word made with it. The affixes that go after any root are not among them. */
    fun krtsOf(dhatu: String, upasargas: List<String> = emptyList(), upapada: String? = null, onEach: () -> Unit = {}): List<StatedWord> = krts.getOrPut(listOf(dhatu, null, upasargas, upapada)) {
        val found = linkedMapOf<String, StatedWord>()
        val relations = if (upapada == null) listOf(null) else listOf(UpapadaRelation.KARMAN, UpapadaRelation.ADHIKARANA, UpapadaRelation.SUP, UpapadaRelation.KARANA)
        val named = krtRules.map { it.sutra }.toSet()
        for (sense in krtRules.flatMap { it.senses }.distinct().filterNot { it == DerivationalMeaning.TUMARTHA }) {
            onEach()
            relations.parallelStream().map { relation ->
                runCatching { KrtSenseEngine().deriveAll(KrtSenseRequest(dhatu, sense, upapada, relation, upasargas)) }.getOrDefault(emptyList())
            }.toList().flatten().filter { it.spelling == null && it.sutra in named }
                .forEach { found.putIfAbsent(plain(it.affix), StatedWord(it.stem, it.affix, it.sutra, sense, it.derivation)) }
        }
        found.values.toList()
    }

    /** The words of the sūtra [number], a vārttika's too. */
    fun sutraText(number: String): String? = UnadiWords.sutraText(number) ?: texts[number]
    private val texts by lazy { Ashtadhyayi.executableSutras.filterIsInstance<Sutra<*, *>>().associate { it.sutra to it.text } }

    /** The words of a root with [affix]; [upapada] is the word before it (कुम्भ in कुम्भकार), its case unsaid. */
    fun krt(dhatu: String, affix: String, upasargas: List<String> = emptyList(), upapada: String? = null, nic: Boolean = false): List<StatedWord> =
        krts.getOrPut(listOf(dhatu, plain(affix), upasargas, upapada, nic)) {
            val engine = KrtSenseEngine()
            val written = (krtRules.flatMap { it.affixes }.firstOrNull { plain(it) == plain(affix) } ?: affix)
            val senses = krtRules.filter { rule -> rule.affixes.any { plain(it) == plain(affix) } }.flatMap { it.senses }.distinct()
            val relations = if (upapada == null) listOf(null) else listOf(UpapadaRelation.KARMAN, UpapadaRelation.ADHIKARANA, UpapadaRelation.SUP, UpapadaRelation.KARANA)
            fun words(meant: DerivationalEnvironment?) = relations.firstNotNullOfOrNull { relation ->
                senses.flatMap { sense ->
                    runCatching { engine.deriveAll(KrtSenseRequest(dhatu, sense, upapada, relation, upasargas, nic, setOfNotNull(meant), affix = written)) }.getOrDefault(emptyList())
                        .filter { it.spelling == null }.map { StatedWord(it.stem, it.affix, it.sutra, sense, it.derivation, meant) }
                }.distinctBy { Triple(it.stem, it.affix, it.sutra) }.takeIf { it.isNotEmpty() }
            }
            words(null) ?: conditions.asSequence().mapNotNull(::words).firstOrNull().orEmpty()
        }
}
