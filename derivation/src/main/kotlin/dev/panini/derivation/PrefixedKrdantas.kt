package dev.panini.derivation

import dev.panini.core.KrtAffix
import dev.panini.core.Linga
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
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
    private data class Source(val root: String, val affix: KrtAffix, val plain: String, val nic: Boolean = false, val prayoga: Prayoga = Prayoga.KARTARI, val option: Int = 0,
        /** For शतृ: what the stem was made with and, where no class sign stands after it, its root (7.1.78–7.1.81). */
        val madeWith: Set<String> = emptySet(), val madeFrom: String? = null,
        /** In place of लृट् (3.3.14): करिष्यत्, करिष्यमाण. */
        val future: Boolean = false)

    private val engine = ThreadLocal.withInitial { KrdantaEngine() }
    /** The roots do not change, so every instance shares one list. */
    private val sources: List<Source> = shared ?: synchronized(lock) { shared ?: DerivedListCache.lines("krt-stems", ::encode, ::decode, ::found).also { shared = it } }

    private fun found(): List<Source> = AFFIXES.flatMap { affix ->
        DhatuPatha.all.map { it.id }.parallelStream().map { root -> stem(root, affix, emptyList())?.let { Source(root, affix, it) } }.toList().filterNotNull()
    } + DhatuPatha.all.map { it.id }.parallelStream().map { root -> stem(root, KrtAffix.KTA, emptyList(), nic = true)?.let { Source(root, KrtAffix.KTA, it, nic = true) } }.toList().filterNotNull() +
        // 3.2.124: शतृ where the root is parasmaipada, शानच् where it is ātmanepada (1.4.99, 1.4.100) and, for the thing done, after every root: कुर्वत्, कुर्वाण, क्रियमाण.
        DhatuPatha.all.parallelStream().flatMap { root -> buildList {
            // 3.3.14: the same two in place of लृट्: करिष्यत्, करिष्यमाण. The passive is written like the ātmanepada.
            if (root.pada != PadaType.ATMANEPADA) for (future in listOf(false, true)) add(Source(root.id, KrtAffix.SHATR, "", future = future))
            // 1.3.66 भुजोऽनवने: भुज्, listed as parasmaipada, is ātmanepada when it means eating: भुञ्जान.
            if (root.pada != PadaType.PARASMAIPADA || root.id == "07.0017") add(Source(root.id, KrtAffix.SHANAC, ""))
            add(Source(root.id, KrtAffix.SHANAC, "", future = true))
            add(Source(root.id, KrtAffix.SHANAC, "", prayoga = Prayoga.KARMANI))
        }.stream() }.map { source -> productive(source, emptyList())?.let { made ->
            if (source.affix == KrtAffix.SHATR) source.copy(plain = made.surface, madeWith = made.satrMaking, madeFrom = made.satrRoot) else source.copy(plain = made.surface) } }.toList().filterNotNull() +
        // 8.2.33: क्त after द्रुह्, मुह्, स्नुह् and स्निह् has two forms: मूढ, मुग्ध.
        listOf("04.0094", "04.0095", "04.0096", "04.0097").mapNotNull { root -> stem(Source(root, KrtAffix.KTA, "", option = 1), emptyList())?.let { Source(root, KrtAffix.KTA, it, option = 1) } } +
        // खल् comes only with ईषत्, दुस् or सु (3.3.126), so its plain stem is read off the one with सु: सुलभ gives लभ.
        DhatuPatha.all.map { it.id }.parallelStream().map { root -> stem(root, KrtAffix.KHAL, listOf("सु"))?.takeIf { it.startsWith("सु") && it.length > 2 }?.let { Source(root, KrtAffix.KHAL, it.removePrefix("सु")) } }.toList().filterNotNull()
    /** The plain stems by their sounds after the first, which a prefix leaves as they are (सं + कृत: सङ्कृत; अभि + सिक्त: अभिषिक्त). */
    private val byTail: Map<String, List<Source>> = sources.flatMap { source ->
        // नुम् stands inside the affix in भवन्तः and भवन्ती.
        listOfNotNull(tail(source.plain), tail(source.plain).takeIf { source.affix == KrtAffix.SHATR }?.let { it.dropLast(1) + "न्त" }).map { it to source }
    }.filter { it.first.isNotEmpty() }.groupBy({ it.first }, { it.second })
    private val derived = ConcurrentHashMap<Pair<Source, String>, List<PratipadikaEntry>>()

    /** The participles without a prefix, for an [OnDemandParadigms] to hold. */
    fun participles(): List<PratipadikaEntry> = DerivedListCache.lines("participles", ::encodeEntry, ::decodeEntry, ::madeParticiples)

    private fun madeParticiples(): List<PratipadikaEntry> = sources.filter { it.affix in QUALIFYING && it.affix != KrtAffix.KHAL }.parallelStream().flatMap { entries(it.plain, it).stream() }.toList().distinct()

    /** The prefixed stems [word] may be a case form of. */
    fun stemsFor(word: String): List<PratipadikaEntry> {
        val text = normalized(word)
        return Upasarga.entries.map { it.upadesha }.flatMap { upasarga ->
            val written = written(upasarga)
            if (text.first() != written.first()) return@flatMap emptyList()
            // Sandhi may make the prefix a letter shorter (प्र + एति) or longer (उद् + हृत: उद्धृत).
            // The सुट् of संस्कार is one more letter and its virāma.
            ((written.length - 1)..(written.length + 3)).filter { it in 1 until text.length }.flatMap { at ->
                (1..(text.length - at)).filter { text.length - at - it <= LONGEST_ENDING }.flatMap { length ->
                    byTail[text.substring(at, at + length)].orEmpty().filter { fits(it.plain.first(), text[at - 1]) }
                }
            }.distinct().map { it to upasarga }
        }.parallelStream().flatMap { (source, upasarga) -> prefixed(source, listOf(upasarga)).stream() }.toList().filter { begins(text, it) }.distinct() +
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
        }.distinct().parallelStream().flatMap { (source, pair) -> prefixed(source, pair).stream() }.toList().filter { begins(text, it) }.distinct()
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
        derived.getOrPut(source to upasargas.joinToString("+")) { stem(source, upasargas)?.let { entries(it, source) }.orEmpty() + adorned(source, upasargas).flatMap { entries(it, source) } }

    /** 6.1.137 and 6.1.138 give कृ a सुट् after सम्, परि and उप in the sense of adorning or gathering: संस्कार, परिष्कृत, उपस्कार, beside उपकार in any other. */
    private fun adorned(source: Source, upasargas: List<String>): List<String> {
        if (source.root != "08.0010" || source.nic || upasargas.singleOrNull() !in setOf("सम्", "परि", "उप")) return emptyList()
        val samjna = when (source.affix) { KrtAffix.GHAN -> dev.panini.shiksha.Samjna.GHAN; KrtAffix.KTA -> dev.panini.shiksha.Samjna.KTA; KrtAffix.KTIN -> dev.panini.shiksha.Samjna.KTIN; else -> return emptyList() }
        return listOfNotNull(runCatching { engine.get().derive(KrdantaDerivationRequest(source.root, samjna, upasargas.single(), environments = setOf(DerivationalEnvironment.BHUSHANA))).final.surface }.getOrNull())
    }

    private fun productive(source: Source, upasargas: List<String>): KrdantaSourceStem.Productive? =
        runCatching { engine.get().deriveSourceStem(source.root, source.affix.upadesha, upasargas = upasargas, prayoga = source.prayoga, future = source.future) }.getOrNull() as? KrdantaSourceStem.Productive

    private fun stem(source: Source, upasargas: List<String>): String? = when {
        source.option > 0 -> runCatching { engine.get().deriveAll(KrdantaDerivationRequest(source.root, dev.panini.shiksha.Samjna.KTA, upasarga = upasargas.lastOrNull())) }.getOrNull()
            ?.map { it.final.surface }?.distinct()?.getOrNull(source.option)?.takeIf { upasargas.size < 2 }
        source.affix == KrtAffix.SHATR || source.affix == KrtAffix.SHANAC -> productive(source, upasargas)?.surface
        else -> stem(source.root, source.affix, upasargas, source.nic)
    }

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

    /** नुम् may stand before the त् of शतृ, so a stem in it is compared without that त्. */
    private fun begins(text: String, entry: PratipadikaEntry) =
        text.startsWith(if (entry.madeWith.isEmpty()) normalized(entry.text).dropLast(1) else OnDemandParadigms.head(entry.text))

    /** The stem, and for शतृ and शानच् the feminines made from it: भवन्ती (4.1.6), तुदन्ती and तुदती, कुर्वाणा (4.1.4). */
    private fun entries(stem: String, source: Source): List<PratipadikaEntry> = when (source.affix) {
        KrtAffix.SHATR -> listOf(entry(stem, source.affix).copy(madeWith = source.madeWith, madeFrom = source.madeFrom)) + feminine(StriPratyayaRequest(stem, dev.panini.shiksha.Samjna.NIP,
            setOf(dev.panini.core.ItMarker.U), source.madeWith, source.madeFrom)).map { PratipadikaEntry(it, setOf(Linga.STRI), lingaPratyaya = "ङीप्") }
        KrtAffix.SHANAC -> listOf(entry(stem, source.affix)) + feminine(StriPratyayaRequest(stem, dev.panini.shiksha.Samjna.TAP)).map {
            PratipadikaEntry(it, setOf(Linga.STRI), lingaPratyaya = "टाप्", stemFormation = NominalStemFormation.AP) }
        else -> listOf(entry(stem, source.affix))
    }

    private val feminines = ThreadLocal.withInitial { StriPratyayaEngine() }
    private fun feminine(request: StriPratyayaRequest): List<String> = runCatching { feminines.get().deriveAll(request) }.getOrDefault(emptyList())
        .filter { result -> result.applications.none { it.sutra in setOf("8.4.46", "8.4.47") } }.map { it.final.surface }.distinct()

    private fun entry(stem: String, affix: KrtAffix): PratipadikaEntry {
        if (affix in QUALIFYING) return PratipadikaEntry(stem, QUALIFYING.getValue(affix), lingaPratyaya = affix.upadesha)
        val senses = if (affix == KrtAffix.GHAN) setOf(LingaSemanticClass.BHAVA) else emptySet()
        val gender = LinganushasanamEngine().resolveOrNull(LingaRuleContext(stem, pratyaya = affix.upadesha, semanticClasses = senses))
        return PratipadikaEntry(stem, gender?.lingas.orEmpty(), lingaRuleIds = setOfNotNull(gender?.ruleId), lingaPratyaya = affix.upadesha, lingaSemanticClasses = senses)
    }

    internal companion object {
        private val lock = Any()
        @Volatile private var shared: List<Source>? = null

        private fun encode(source: Source): String = with(source) { listOf(root, affix.name, plain, nic, prayoga.name, option, madeWith.joinToString(","), madeFrom.orEmpty(), future).joinToString("\t") }
        private fun decode(line: String): Source = line.split('\t').let { (root, affix, plain, nic, prayoga) -> line.split('\t').drop(5).let { (option, madeWith, madeFrom, future) ->
            Source(root, KrtAffix.valueOf(affix), plain, nic.toBooleanStrict(), Prayoga.valueOf(prayoga), option.toInt(), set(madeWith), madeFrom.ifEmpty { null }, future.toBooleanStrict()) } }

        /** All that [entries] sets on a participle; the text is its upadeśa too. */
        fun encodeEntry(entry: PratipadikaEntry): String = with(entry) { listOf(text, linga.joinToString(",") { it.name }, lingaPratyaya.orEmpty(), stemFormation.name, madeWith.joinToString(","), madeFrom.orEmpty()).joinToString("\t") }
        fun decodeEntry(line: String): PratipadikaEntry = line.split('\t').let { (text, lingas, affix, formation, madeWith) ->
            PratipadikaEntry(text, set(lingas).map(Linga::valueOf).toSet(), lingaPratyaya = affix.ifEmpty { null }, stemFormation = NominalStemFormation.valueOf(formation),
                madeWith = set(madeWith), madeFrom = line.split('\t')[5].ifEmpty { null }) }
        private fun set(text: String): Set<String> = text.split(',').filter { it.isNotEmpty() }.toSet()

        /** The participles, with the genders they share with their nouns. The feminine of ण्वुल् (कारिका) is another stem. */
        private val QUALIFYING = mapOf(KrtAffix.KTA to setOf(Linga.PUMS, Linga.NAPUMSAKA), KrtAffix.NVUL to setOf(Linga.PUMS, Linga.NAPUMSAKA),
            KrtAffix.TAVYAT to setOf(Linga.PUMS, Linga.NAPUMSAKA), KrtAffix.ANIYAR to setOf(Linga.PUMS, Linga.NAPUMSAKA),
            KrtAffix.YAT to setOf(Linga.PUMS, Linga.NAPUMSAKA), KrtAffix.NYAT to setOf(Linga.PUMS, Linga.NAPUMSAKA),
            KrtAffix.SHATR to setOf(Linga.PUMS, Linga.NAPUMSAKA), KrtAffix.SHANAC to setOf(Linga.PUMS, Linga.NAPUMSAKA),
            KrtAffix.KHAL to setOf(Linga.PUMS, Linga.NAPUMSAKA))
        private val LABIALS = setOf<Varna>(Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA)
        private val AFFIXES = (QUALIFYING.keys - setOf(KrtAffix.KHAL, KrtAffix.SHATR, KrtAffix.SHANAC)).toList() + KrtAffix.GHAN + KrtAffix.KTIN

        private fun normalized(text: String): String = Normalizer.normalize(text, Normalizer.Form.NFC)
        private fun tail(stem: String): String = normalized(stem).drop(1).let { if (it.lastOrNull()?.let { c -> c in 'ा'..'्' } == true) it.dropLast(1) else it }

        /** What a case ending adds: -स्य, -ानाम्, -ाभ्याम्. */
        private const val LONGEST_ENDING = 7

        private fun written(upasarga: String): String = normalized(upasarga).let { if (it == "आङ्") "आ" else it.removeSuffix("्") }

        /** The root's first letter as it may stand after a prefix: itself, ष for स, ण for न, ध for ह; a vowel joins the prefix and leaves no letter of its own.
         * The स् of स्था and स्तम्भ् after उद् is gone by 8.4.61, so त् stands where it was: उत्थित. */
        private fun fits(plain: Char, written: Char): Boolean = plain == written || plain in 'अ'..'औ' || plain == 'स' && written == 'त' ||
            written == mapOf('स' to 'ष', 'न' to 'ण', 'ह' to 'ध', 'ध' to 'ठ')[plain]
    }
}
