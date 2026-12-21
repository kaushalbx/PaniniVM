package dev.panini.derivation

import dev.panini.core.KrtAffix
import dev.panini.core.Linga
import dev.panini.core.LingaSemanticClass
import dev.panini.core.Upasarga
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.linganushasanam.LingaRuleContext
import dev.panini.linganushasanam.LinganushasanamEngine
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import java.text.Normalizer
import java.util.concurrent.ConcurrentHashMap

/**
 * Kṛt stems with an upasarga (उपस्थित, स्वीकार, व्याप्ति) and the participles that qualify a noun (कृत, कर्तव्य), derived only when a word could be one.
 *
 * A word is not split to guess what it is. Its shape only picks which roots and upasargas to try; each is then derived forward by the kṛdanta engine, and the stem
 * is given back only if the word begins as that derived stem does. [OnDemandParadigms] then derives its case forms and compares whole words.
 *
 * घञ् is masculine and क्तिन् feminine by the Liṅgānuśāsana. A participle takes the gender of the noun it qualifies, so it is listed in each it can have.
 */
class PrefixedKrdantas {
    /** [root] is the Dhātupāṭha number, since बुधँ of the भ्वादि (बुधित) and of the दिवादि (बुद्ध) are written alike. */
    private data class Source(val root: String, val affix: KrtAffix, val plain: String)

    private val engine = ThreadLocal.withInitial { KrdantaEngine() }
    private val sources: List<Source> = AFFIXES.flatMap { affix ->
        DhatuPatha.all.map { it.id }.parallelStream().map { root -> stem(root, affix, null)?.let { Source(root, affix, it) } }.toList().filterNotNull()
    }
    /** The plain stems by their sounds after the first, which a prefix leaves as they are (सं + कृत: सङ्कृत; अभि + सिक्त: अभिषिक्त). */
    private val byTail: Map<String, List<Source>> = sources.groupBy { tail(it.plain) }.filterKeys { it.isNotEmpty() }
    private val derived = ConcurrentHashMap<Triple<String, KrtAffix, String>, List<PratipadikaEntry>>()

    /** The participles without a prefix, for an [OnDemandParadigms] to hold. */
    fun participles(): List<PratipadikaEntry> = sources.filter { it.affix in QUALIFYING }.map { it.plain to it.affix }.distinct().map { (stem, affix) -> entry(stem, affix) }

    /** The prefixed stems [word] may be a case form of. */
    fun stemsFor(word: String): List<PratipadikaEntry> {
        val text = normalized(word)
        return Upasarga.entries.map { it.upadesha }.flatMap { upasarga ->
            val written = written(upasarga)
            if (text.first() != written.first()) return@flatMap emptyList()
            // Sandhi may make the prefix a letter shorter (प्र + एति) or longer (उद् + हृत: उद्धृत).
            ((written.length - 1)..(written.length + 2)).filter { it in 1 until text.length }.flatMap { at ->
                (1..(text.length - at)).filter { text.length - at - it <= LONGEST_ENDING }.flatMap { length ->
                    byTail[text.substring(at, at + length)].orEmpty().filter { fits(it.plain.first(), text[at - 1]) }
                }
            }.distinct().map { it to upasarga }
        }.parallelStream().flatMap { (source, upasarga) -> prefixed(source, upasarga).stream() }.toList().filter { text.startsWith(normalized(it.text).dropLast(1)) }.distinct()
    }

    private fun prefixed(source: Source, upasarga: String): List<PratipadikaEntry> =
        derived.getOrPut(Triple(source.root, source.affix, upasarga)) { listOfNotNull(stem(source.root, source.affix, upasarga)?.let { entry(it, source.affix) }) }

    private fun stem(root: String, affix: KrtAffix, upasarga: String?): String? =
        (runCatching { engine.get().deriveSourceStem(root, affix.upadesha, upasargas = listOfNotNull(upasarga)) }.getOrNull() as? KrdantaSourceStem.Productive)?.surface

    private fun entry(stem: String, affix: KrtAffix): PratipadikaEntry {
        if (affix in QUALIFYING) return PratipadikaEntry(stem, QUALIFYING.getValue(affix), lingaPratyaya = affix.upadesha)
        val senses = if (affix == KrtAffix.GHAN) setOf(LingaSemanticClass.BHAVA) else emptySet()
        val gender = LinganushasanamEngine().resolveOrNull(LingaRuleContext(stem, pratyaya = affix.upadesha, semanticClasses = senses))
        return PratipadikaEntry(stem, gender?.lingas.orEmpty(), lingaRuleIds = setOfNotNull(gender?.ruleId), lingaPratyaya = affix.upadesha, lingaSemanticClasses = senses)
    }

    private companion object {
        /** The participles, with the genders they share with their nouns. The feminine of ण्वुल् (कारिका) is another stem. */
        val QUALIFYING = mapOf(KrtAffix.KTA to setOf(Linga.PUMS, Linga.NAPUMSAKA), KrtAffix.NVUL to setOf(Linga.PUMS, Linga.NAPUMSAKA),
            KrtAffix.TAVYAT to setOf(Linga.PUMS, Linga.NAPUMSAKA), KrtAffix.ANIYAR to setOf(Linga.PUMS, Linga.NAPUMSAKA))
        val AFFIXES = QUALIFYING.keys.toList() + KrtAffix.GHAN + KrtAffix.KTIN

        fun normalized(text: String): String = Normalizer.normalize(text, Normalizer.Form.NFC)
        fun tail(stem: String): String = normalized(stem).drop(1).let { if (it.lastOrNull()?.let { c -> c in 'ा'..'्' } == true) it.dropLast(1) else it }

        /** What a case ending adds: -स्य, -ानाम्, -ाभ्याम्. */
        const val LONGEST_ENDING = 7

        fun written(upasarga: String): String = normalized(upasarga).let { if (it == "आङ्") "आ" else it.removeSuffix("्") }

        /** The root's first letter as it may stand after a prefix: itself, ष for स, ण for न, ध for ह; a vowel joins the prefix and leaves no letter of its own. */
        fun fits(plain: Char, written: Char): Boolean = plain == written || plain in 'अ'..'औ' ||
            written == mapOf('स' to 'ष', 'न' to 'ण', 'ह' to 'ध', 'ध' to 'ठ')[plain]
    }
}
