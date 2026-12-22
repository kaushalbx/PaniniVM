package dev.panini.derivation

import dev.panini.core.KrtAffix
import dev.panini.core.Linga
import dev.panini.core.LingaSemanticClass
import dev.panini.core.Upasarga
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.linganushasanam.LingaRuleContext
import dev.panini.linganushasanam.LinganushasanamEngine
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import java.text.Normalizer
import java.util.concurrent.ConcurrentHashMap

/**
 * Kṛt stems with an upasarga (उपस्थित, स्वीकार, व्याप्ति) and the participles that qualify a noun (कृत, कर्तव्य, कार्य, the causative दर्शित), derived only when a word could be one.
 *
 * A word is not split to guess what it is. Its shape only picks which roots and upasargas to try; each is then derived forward by the kṛdanta engine, and the stem
 * is given back only if the word begins as that derived stem does. [OnDemandParadigms] then derives its case forms and compares whole words.
 *
 * घञ् is masculine and क्तिन् feminine by the Liṅgānuśāsana. A participle takes the gender of the noun it qualifies, so it is listed in each it can have.
 */
class PrefixedKrdantas {
    /** [root] is the Dhātupāṭha number, since बुधँ of the भ्वादि (बुधित) and of the दिवादि (बुद्ध) are written alike. */
    private data class Source(val root: String, val affix: KrtAffix, val plain: String, val nic: Boolean = false)

    private val engine = ThreadLocal.withInitial { KrdantaEngine() }
    private val sources: List<Source> = AFFIXES.flatMap { affix ->
        DhatuPatha.all.map { it.id }.parallelStream().map { root -> stem(root, affix, emptyList())?.let { Source(root, affix, it) } }.toList().filterNotNull()
    } + DhatuPatha.all.map { it.id }.parallelStream().map { root -> stem(root, KrtAffix.KTA, emptyList(), nic = true)?.let { Source(root, KrtAffix.KTA, it, nic = true) } }.toList().filterNotNull() +
        // खल् comes only with ईषत्, दुस् or सु (3.3.126), so its plain stem is read off the one with सु: सुलभ gives लभ.
        DhatuPatha.all.map { it.id }.parallelStream().map { root -> stem(root, KrtAffix.KHAL, listOf("सु"))?.takeIf { it.startsWith("सु") && it.length > 2 }?.let { Source(root, KrtAffix.KHAL, it.removePrefix("सु")) } }.toList().filterNotNull()
    /** The plain stems by their sounds after the first, which a prefix leaves as they are (सं + कृत: सङ्कृत; अभि + सिक्त: अभिषिक्त). */
    private val byTail: Map<String, List<Source>> = sources.groupBy { tail(it.plain) }.filterKeys { it.isNotEmpty() }
    private val derived = ConcurrentHashMap<Pair<Source, String>, List<PratipadikaEntry>>()

    /** The participles without a prefix, for an [OnDemandParadigms] to hold. */
    fun participles(): List<PratipadikaEntry> = sources.filter { it.affix in QUALIFYING && it.affix != KrtAffix.KHAL }.map { it.plain to it.affix }.distinct().map { (stem, affix) -> entry(stem, affix) }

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
        }.parallelStream().flatMap { (source, upasarga) -> prefixed(source, listOf(upasarga)).stream() }.toList().filter { text.startsWith(normalized(it.text).dropLast(1)) }.distinct() +
            twoPrefixes(text)
    }

    /**
     * Two upasargas (सम् + आङ् + गत: समागत; सम् + उद् + स्थित: समुत्थित). The written prefix only picks the pairs to try: the first upasarga must begin the
     * word and the second's first sound must show in what stands before the root. Each pair is derived forward and kept only if the word begins as its stem.
     */
    private fun twoPrefixes(text: String): List<PratipadikaEntry> {
        val firsts = Upasarga.entries.map { it.upadesha }.filter { written(it).first() == text.first() }
        if (firsts.isEmpty()) return emptyList()
        val candidates = (2 until text.length).flatMap { at ->
            (1..(text.length - at)).filter { text.length - at - it <= LONGEST_ENDING }.flatMap { length ->
                byTail[text.substring(at, at + length)].orEmpty().filter { fits(it.plain.first(), text[at - 1]) }.map { it to text.substring(0, at - 1) }
            }
        }.distinct()
        return candidates.flatMap { (source, before) ->
            firsts.flatMap { first -> Upasarga.entries.map { it.upadesha }.filter { second -> second != first && shows(second, before.drop(written(first).length - 1)) }.map { listOf(first, it) } }
                .map { source to it }
        }.distinct().parallelStream().flatMap { (source, pair) -> prefixed(source, pair).stream() }.toList().filter { text.startsWith(normalized(it.text).dropLast(1)) }.distinct()
    }

    /** The second upasarga leaves its first sound in the written prefix: a consonant as itself, a vowel as its sign (आ as ा). */
    private fun shows(upasarga: String, rest: String): Boolean {
        val w = written(upasarga)
        if (rest.isEmpty()) return false
        val first = w.first()
        if (first !in 'अ'..'औ') return first in rest || mapOf('स' to 'ष', 'न' to 'ण')[first]?.let { it in rest } == true
        val sign = mapOf('आ' to 'ा', 'इ' to 'ि', 'ई' to 'ी', 'उ' to 'ु', 'ऊ' to 'ू', 'ए' to 'े', 'ओ' to 'ो', 'अ' to null)[first]
        return first in rest || sign != null && sign in rest || first == 'अ' || w.drop(1).firstOrNull()?.let { it in rest } == true
    }

    private fun prefixed(source: Source, upasargas: List<String>): List<PratipadikaEntry> =
        derived.getOrPut(source to upasargas.joinToString("+")) { listOfNotNull(stem(source.root, source.affix, upasargas, source.nic)?.let { entry(it, source.affix) }) }

    private fun stem(root: String, affix: KrtAffix, upasargas: List<String>, nic: Boolean = false): String? =
        if (!taught(root, affix)) null else (runCatching { engine.get().deriveSourceStem(root, affix.upadesha, sanadiPratyayas = if (nic) listOf("णिच्") else emptyList(), upasargas = upasargas) }.getOrNull() as? KrdantaSourceStem.Productive)?.surface

    /** 3.1.97 अचो यत्, 3.1.98 पोरदुपधात्; 3.1.124 ऋहलोर्ण्यत् elsewhere: देय, लभ्य; कार्य, पाठ्य. The other affixes follow any root. */
    private fun taught(root: String, affix: KrtAffix): Boolean {
        if (affix != KrtAffix.YAT && affix != KrtAffix.NYAT) return true
        val sounds = runCatching { requireNotNull(DhatuPatha.find(root)).derivationalSurface.toVarnas() }.getOrNull() ?: return false
        val last = sounds.last()
        val yat = last is Svara && last !in setOf(Svara.R, Svara.RR) || last in LABIALS && sounds.getOrNull(sounds.lastIndex - 1) == Svara.A
        return yat == (affix == KrtAffix.YAT)
    }

    private fun entry(stem: String, affix: KrtAffix): PratipadikaEntry {
        if (affix in QUALIFYING) return PratipadikaEntry(stem, QUALIFYING.getValue(affix), lingaPratyaya = affix.upadesha)
        val senses = if (affix == KrtAffix.GHAN) setOf(LingaSemanticClass.BHAVA) else emptySet()
        val gender = LinganushasanamEngine().resolveOrNull(LingaRuleContext(stem, pratyaya = affix.upadesha, semanticClasses = senses))
        return PratipadikaEntry(stem, gender?.lingas.orEmpty(), lingaRuleIds = setOfNotNull(gender?.ruleId), lingaPratyaya = affix.upadesha, lingaSemanticClasses = senses)
    }

    private companion object {
        /** The participles, with the genders they share with their nouns. The feminine of ण्वुल् (कारिका) is another stem. */
        val QUALIFYING = mapOf(KrtAffix.KTA to setOf(Linga.PUMS, Linga.NAPUMSAKA), KrtAffix.NVUL to setOf(Linga.PUMS, Linga.NAPUMSAKA),
            KrtAffix.TAVYAT to setOf(Linga.PUMS, Linga.NAPUMSAKA), KrtAffix.ANIYAR to setOf(Linga.PUMS, Linga.NAPUMSAKA),
            KrtAffix.YAT to setOf(Linga.PUMS, Linga.NAPUMSAKA), KrtAffix.NYAT to setOf(Linga.PUMS, Linga.NAPUMSAKA),
            KrtAffix.KHAL to setOf(Linga.PUMS, Linga.NAPUMSAKA))
        val LABIALS = setOf<Varna>(Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA)
        val AFFIXES = (QUALIFYING.keys - KrtAffix.KHAL).toList() + KrtAffix.GHAN + KrtAffix.KTIN

        fun normalized(text: String): String = Normalizer.normalize(text, Normalizer.Form.NFC)
        fun tail(stem: String): String = normalized(stem).drop(1).let { if (it.lastOrNull()?.let { c -> c in 'ा'..'्' } == true) it.dropLast(1) else it }

        /** What a case ending adds: -स्य, -ानाम्, -ाभ्याम्. */
        const val LONGEST_ENDING = 7

        fun written(upasarga: String): String = normalized(upasarga).let { if (it == "आङ्") "आ" else it.removeSuffix("्") }

        /** The root's first letter as it may stand after a prefix: itself, ष for स, ण for न, ध for ह; a vowel joins the prefix and leaves no letter of its own.
         * The स् of स्था and स्तम्भ् after उद् is gone by 8.4.61, so त् stands where it was: उत्थित. */
        fun fits(plain: Char, written: Char): Boolean = plain == written || plain in 'अ'..'औ' || plain == 'स' && written == 'त' ||
            written == mapOf('स' to 'ष', 'न' to 'ण', 'ह' to 'ध', 'ध' to 'ठ')[plain]
    }
}
