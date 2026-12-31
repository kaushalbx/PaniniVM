package dev.panini.derivation

import dev.panini.ashtadhyayi.adhyaya6.pada1.DivoJhalSutra
import dev.panini.ashtadhyayi.adhyaya6.pada1.NaGoshvanSutra
import dev.panini.ashtadhyayi.adhyaya6.pada1.NonGdhatvohSutra
import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitSutras
import dev.panini.phitsutra.PhitWord
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope

/** The accented vowel of an upasarga, by the Phiṭsūtras 4.13 and 1.1. */
internal fun upasargaVowel(upasarga: String): Int = PhitSutras.accentsOf(PhitWord(upasarga, arthas = setOf(PhitArtha.UPASARGA))).first().svara.udatta.single()

/** What the first member of a tatpuruṣa is, where 6.2 asks for it. The speaker states it. */
enum class PurvapadaKind { TULYARTHA, TRTIYA, SAPTAMI, UPAMANA, AVYAYA, DVITIYA, KRTYA, CATURTHI }

/** A word with its accents and the sūtras that gave them. */
data class AccentedForm(val word: AccentedWord, val applications: List<DerivationApplication>) {
    val surface: String get() = word.surface

    /**
     * The word as it is written in accented texts: the anudātta after an udātta is svarita (8.4.66) and takes ॑, the other
     * anudāttas take ॒, and those that follow a svarita are left bare (1.2.39 स्वरितात्संहितायामनुदात्तानाम्): पच॑ति, क॒र॒णीय॑.
     */
    fun marked(): String {
        val accents = word.accents.toMutableList()
        for (i in 1..accents.lastIndex) if (accents[i] == AccentType.ANUDATTA && word.accents[i - 1] == AccentType.UDATTA &&
            accents.getOrNull(i + 1) !in setOf(AccentType.UDATTA, AccentType.SVARITA)) accents[i] = AccentType.SVARITA
        var afterSvarita = false
        val signs = accents.map { accent ->
            when (accent) {
                AccentType.SVARITA -> "\u0951".also { afterSvarita = true }
                AccentType.UDATTA -> "".also { afterSvarita = false }
                // उदात्तस्वरितपरस्य सन्नतरः (1.2.40): before the next udātta the mark comes back, as in अन्वे॑त॒वै.
                else -> if (afterSvarita) "" else "\u0952"
            }
        }.toMutableList()
        for (i in 1 until accents.lastIndex) if (accents[i] == AccentType.ANUDATTA && word.accents[i + 1] != AccentType.ANUDATTA) signs[i] = "\u0952"
        val positions = DevanagariVowelLoci.positions(surface)
        return buildString { surface.forEachIndexed { i, c -> append(c); positions.indexOf(i).takeIf { it >= 0 }?.let { append(signs[it]) } } }
    }
}

/**
 * Works out the accent of a word from its root, its affixes and, for a compound, its members. Each list holds every accent the
 * optional rules allow, the default first.
 *
 * A case form needs the accent of its stem. [krdanta] gives it for a kṛt stem; for any other stem the speaker states it, or takes it from
 * [stem], by the Phiṭsūtras, or from [unadi].
 */
class WordAccent(private val tinantaEngine: TingantaEngine = TingantaEngine(), private val krdantaEngine: KrdantaEngine = KrdantaEngine(),
    private val subantaEngine: SubantaEngine = SubantaEngine()) {

    fun tinanta(request: TingantaDerivationRequest): List<AccentedForm> = of(tinantaEngine.derive(request))

    fun krdanta(request: KrdantaDerivationRequest): List<AccentedForm> = of(krdantaEngine.derive(request)).flatMap { named(it) }.distinctBy { it.word }

    /**
     * A [word] that 6.1.160 or 6.1.201–6.1.221 may name, from the accent it has by its affix: क्ष॒य, but क्षय॑ as a dwelling. [senses] say what is meant by it and [affix] is
     * the one that ends it, where a sūtra asks for them; the speaker states both.
     */
    fun named(word: AccentedWord, senses: Set<ShabdaSense> = emptySet(), affix: String? = null): List<AccentedForm> = named(AccentedForm(word, emptyList()), senses, affix)

    private fun named(form: AccentedForm, senses: Set<ShabdaSense> = emptySet(), affix: String? = null): List<AccentedForm> {
        val state = DerivationState(listOf(DerivationTerm("shabda", form.surface, TermKind.PRATIPADIKA)), stage = DerivationStage.FINAL,
            svaraAssignments = form.word.accents.mapIndexed { i, accent -> SvaraAssignment(i, accent, SvaraAssignmentSource.Lexical("word")) })
        val step = SvaraStep(form.surface, 0, 0, form.word.accents.lastIndex, 0, emptySet(), shabda = ShabdaSvara(form.surface, senses, affix))
        return SvaraWalk.all(state, listOf(step)).map { form(form.surface, it.state, form.applications + it.applications) }.ifEmpty { listOf(form) }
    }

    /**
     * The accents of a stem that is not worked out from a root and an affix, by the Phiṭsūtras: घृ॒त, क॒ल्याण॑. The speaker states its genders and what it means. Give one of
     * them to [inflect] for a case form.
     */
    fun stem(word: PhitWord): List<AccentedForm> = PhitSutras.accentsOf(word).map { (svara, sutra) ->
        val state = DerivationState(listOf(DerivationTerm("phit", word.text, TermKind.PRATIPADIKA)), stage = DerivationStage.FINAL)
        val placed = state.copy(svaraAssignments = word.vowels.indices.map { i ->
            SvaraAssignment(i, when (i) { in svara.udatta -> AccentType.UDATTA; in svara.svarita -> AccentType.SVARITA; else -> AccentType.ANUDATTA }, SvaraAssignmentSource.Lexical(sutra.source)) })
        form(word.text, placed, listOf(DerivationApplication(sutra.source, SutraRole.Vidhi, SutraAction.VIDHI, SutraScope.DERIVATION, sutra.text, state, placed, sutra.hindiExplanation)))
    }

    /**
     * The accents of a stem of which only the form and the genders are known. The numerals and the pronouns are closed lists, so they are known from the form too
     * (फिट् 2.5 पञ्चन्, 2.6 सर्व); nothing else is taken of what it means.
     */
    fun stem(text: String, lingas: Set<Linga>): List<AccentedForm> = stem(PhitWord(text, lingas, setOfNotNull(
        PhitArtha.SANKHYA.takeIf { text in numerals || dev.panini.sankhya.ShatNumeralIdentity.contains(text.toVarnas()) },
        PhitArtha.SARVANAMAN.takeIf { dev.panini.ganapatha.GanaPatha.ganasContaining(text).any { it.sutra == "1.1.27" } })))

    /** An upasarga (फिट् 4.13), and a nipāta (4.12, or 4.16 for the चादि). */
    fun upasarga(text: String): AccentedForm = stem(PhitWord(text, arthas = setOf(PhitArtha.UPASARGA))).first()
    fun nipata(text: String): List<AccentedForm> = stem(PhitWord(text, arthas = setOf(PhitArtha.NIPATA)))

    private val numerals = setOf("द्वि", "त्रि", "चतुर्")

    /** The accents of a verb or kṛt word already derived. */
    fun accented(result: DerivationResult): List<AccentedForm> = of(result)

    private fun of(result: DerivationResult): List<AccentedForm> {
        val state = result.final.copy(svaraAssignments = emptyList(), svaraNimittas = emptyList(),
            appliedSutras = result.applications.filter { it.after.svaraAssignments.isEmpty() }.map { it.sutra })
        val forms = SvaraEngine.alternatives(state) ?: return listOf(
            AccentedForm(AccentedWord(result.final.surface, AccentedSandhi.accents(result)), result.applications.filter { it.after.svaraAssignments.isNotEmpty() }))
        return forms.map { form -> form(result.final.surface, form.state, form.applications) }
    }

    private fun form(surface: String, state: DerivationState, applications: List<DerivationApplication>) =
        AccentedForm(AccentedWord(surface, state.svaraAssignments.sortedBy { it.vowelIndex }.map { it.accent }), applications)

    /**
     * A case form of a stem whose accent is known. A case ending is anudātta (3.1.4), but takes the udātta where the stem's accented vowel
     * became a semivowel (6.1.174, else 8.2.4 makes it svarita) or was dropped (6.1.161), after a stem of one vowel (6.1.168), in नाम् (6.1.177), and after the
     * numerals (6.1.179–6.1.180). A vocative is accented on its first vowel (6.1.198). [uttarapada] is the last member where the stem is a compound not formed
     * by a नित्य rule (6.1.169), and [chandas] says that the form is Vedic (6.1.170); the speaker states both.
     */
    fun inflect(stem: AccentedWord, vibhakti: Vibhakti, vacana: Vacana, linga: Linga = Linga.PUMS, vocative: Boolean = false,
        sourceSuffixUpadeshas: Set<String> = emptySet(), uttarapada: String? = null, chandas: Boolean = false,
        stemFormation: NominalStemFormation = NominalStemFormation.UNSPECIFIED): List<AccentedForm> {
        // तिसृ and चतसृ are the feminine of त्रि and चतुर् (7.2.99).
        val feminineNumeral = mapOf("तिसृ" to "त्रि", "चतसृ" to "चतुर्")[stem.surface]
        val result = subantaEngine.derive(SubantaDerivationRequest(feminineNumeral ?: stem.surface, vibhakti, vacana, if (feminineNumeral != null) Linga.STRI else linga, sambodhana = vocative, stemFormation = stemFormation, sourceSuffixUpadeshas = sourceSuffixUpadeshas))
        val surface = result.final.surface
        val sounds = surface.toVarnas()
        val total = sounds.count { it is Svara }
        val carrier = stem.accents.indexOfLast { it != AccentType.ANUDATTA }
        // A stem with two accents (वनस्पति) moves only the last; the vocative has one again.
        val earlier = if (vocative) emptyList() else stem.accents.indices.filter { it < carrier && stem.accents[it] != AccentType.ANUDATTA }
        val stemLast = stem.accents.lastIndex
        val yan = carrier == stemLast && stem.surface != "दिव्" /* द्युभ्याम् (6.1.131): the य् is within the stem */ && result.applications.any { it.sutra in setOf("6.1.77", "6.4.82", "6.4.83") }
        val dropped = carrier == stemLast && result.applications.any { it.sutra in setOf("6.4.134", "6.4.142", "6.4.143", "7.1.88") }
        val sarvanamasthana = vibhakti == Vibhakti.PRATHAMA || vibhakti == Vibhakti.DVITIYA && vacana != Vacana.BAHUVACANA
        // The ending begins after the stem's last vowel, unless that vowel is gone or joined with the ending's own.
        val endingFirst = (if (yan || dropped) stemLast else stemLast + 1).coerceAtMost(total - 1)
        val firstSound = sounds.withIndex().filter { (_, v) -> v is Svara }.map { it.index }.let { at ->
            // The य् of भ्याम् and भ्यस् is their second sound: द्युभ्या॑म्, प॒ञ्चभ्यः॑.
            (at[endingFirst] - 1).let { i -> if (sounds.getOrNull(i) == Vyanjana.YA && sounds.getOrNull(i - 1) == Vyanjana.BHA) sounds[i - 1] else sounds.getOrNull(i) } }
        val sup = SupSvara(stem.surface, vibhakti, vacana, firstSound, chandas, sourceSuffixUpadeshas)
        val ending = { marks: Set<SvaraMark> -> SvaraStep("सुप्", 0, endingFirst, total - 1, (endingFirst - 1).coerceAtLeast(0), marks, sup = sup.takeIf { !vocative }) }
        val lastStemVowel = stem.surface.toVarnas().last { it is Svara }
        val oblique = vibhakti !in setOf(Vibhakti.PRATHAMA, Vibhakti.DVITIYA)
        val nam = vibhakti == Vibhakti.SASTHI && vacana == Vacana.BAHUVACANA && firstSound in setOf(Vyanjana.NA, Vyanjana.NNA) &&
            // The न of आत्मनाम् is the stem's own.
            stem.surface.toVarnas().last() != Vyanjana.NA
        val marks = when {
            vocative -> setOf(SvaraMark.AMANTRITA)
            stem.surface == "तिसृ" && vibhakti == Vibhakti.PRATHAMA && vacana == Vacana.BAHUVACANA -> setOf(SvaraMark.TISR_JAS)
            !sarvanamasthana && chandas && AncuStems.names(stem.surface) -> setOf(SvaraMark.ANC_VIBHAKTI)
            "6.4.138" in result.applications.map { it.sutra } -> setOf(SvaraMark.CAU)
            DivoJhalSutra.bars(sup) -> setOf(SvaraMark.PIT_OR_SUP)
            !sarvanamasthana && stem.surface in udidam -> setOf(SvaraMark.UDIDAM)
            // अष्टाभिः with the आ of 7.2.84; अष्टभिः keeps 6.1.180.
            stem.surface == "अष्टन्" && oblique && surface.startsWith("अष्टा") && firstSound is Vyanjana && vibhakti != Vibhakti.SASTHI -> setOf(SvaraMark.ASHTAN_DIRGHA)
            !sarvanamasthana && carrier == stemLast && ("शतृँ" in sourceSuffixUpadeshas || stem.surface in setOf("बृहत्", "महत्")) &&
                // अनुमः and नद्यजादी: the ending begins with a vowel, right after the stem's own final consonant.
                firstSound == stem.surface.toVarnas().last() -> setOf(SvaraMark.SHATR_AJADI)
            isShatTriCatur(stem.surface) && firstSound is Vyanjana && endingFirst > stemLast && vibhakti != Vibhakti.PRATHAMA ->
                setOf(SvaraMark.SHAT_HALADI) + (if (total >= 3 && firstSound in jhal) setOf(SvaraMark.SHAT_JHALADI) else emptySet())
            oblique && uttarapada != null && carrier == stemLast && ekacInSu(AccentedWord.of(uttarapada, 0), uttarapada.toVarnas().last { it is Svara }) ->
                setOf(SvaraMark.ANITYASAMASA_EKAC, SvaraMark.PIT_OR_SUP)
            oblique && ekacInSu(stem, lastStemVowel) -> setOf(SvaraMark.EKAC_VIBHAKTI)
            nam && carrier == stemLast && lastStemVowel in hrasva -> setOf(SvaraMark.NAM)
            dropped -> setOf(SvaraMark.UDATTA_LOPA)
            else -> setOf(SvaraMark.PIT_OR_SUP)
        }
        val placed = result.final.copy(appliedSutras = emptyList(), svaraNimittas = emptyList(),
            svaraAssignments = listOf(SvaraAssignment(carrier.coerceAtMost(total - 1), stem.accents[carrier], SvaraAssignmentSource.Lexical("stem"))))
        if (yan && marks == setOf(SvaraMark.PIT_OR_SUP)) {
            val junction = SvaraJunction(SvaraJunctionKind.YAN, stem.accents[carrier], AccentType.ANUDATTA, endingFirst, padadi = false, ajadiVibhakti = !sarvanamasthana && !NonGdhatvohSutra.bars(sourceSuffixUpadeshas))
            return AccentedSandhi.settle(placed.copy(svaraAssignments = List(total) { i ->
                SvaraAssignment(i, AccentType.ANUDATTA, SvaraAssignmentSource.Lexical("stem")) }), junction).map { (state, done) -> form(surface, state, done).with(earlier) }
        }
        return SvaraWalk.all(placed, listOf(ending(marks))).map { form(surface, it.state, it.applications).with(earlier) }
    }

    /** The earlier accents of a stem that has more than one, which the ending leaves alone. */
    private fun AccentedForm.with(earlier: List<Int>): AccentedForm = if (earlier.isEmpty()) this else
        copy(word = word.copy(accents = word.accents.mapIndexed { i, accent -> if (i in earlier) AccentType.UDATTA else accent }))

    /**
     * A finished word [surface] in the Vedic तवै (3.4.9, 3.4.14), with the [upasarga] that stands right before it: कर्त॒वै (6.1.200), अन्वे॑त॒वै (6.2.51). The upasargas
     * are accented on their first vowel, अभि on its last (उपसर्गाश्चाभिवर्जम्, Phiṭsūtra).
     */
    fun tavai(surface: String, upasarga: String? = null): AccentedForm {
        require(surface.endsWith("तवै")) { "$surface does not end in तवै." }
        val last = surface.toVarnas().count { it is Svara } - 1
        val state = DerivationState(listOf(DerivationTerm("tavai", surface, TermKind.PRATIPADIKA)), stage = DerivationStage.FINAL)
        val step = if (upasarga == null) SvaraStep("तवै", 0, last - 1, last, last - 2, setOf(SvaraMark.TAVAI))
            else SvaraStep(upasarga, 0, last - 1, last, upasargaVowel(upasarga), setOf(SvaraMark.GATI_TAVAI))
        return SvaraWalk.all(state, listOf(step)).single().let { form(surface, it.state, it.applications) }
    }

    /** सौ एकाच् (6.1.168), without the stems 6.1.182 keeps out. */
    private fun ekacInSu(stem: AccentedWord, vowel: dev.panini.shiksha.Varna): Boolean = stem.accents.size == 1 && !NaGoshvanSutra.bars(stem.surface, vowel)

    /** षट्त्रिचतुर्: the numerals of 1.1.24, एकादशन् and the rest included, with त्रि and चतुर्. */
    private fun isShatTriCatur(stem: String) = stem == "त्रि" || stem == "चतुर्" || dev.panini.sankhya.ShatNumeralIdentity.contains(stem.toVarnas())
    /** The stems of 6.1.171 in this list: इदम्, अप्, पुम्स्, रै, दिव्, and पदादि up to निश्. */
    private val udidam = setOf("इदम्", "अप्", "पुम्स्", "रै", "दिव्", "पद्", "दत्", "नस्", "मास्", "हृद्", "निश्")
    private val hrasva = setOf(Svara.A, Svara.I, Svara.U, Svara.R, Svara.L)
    private val jhal = setOf(Vyanjana.BHA, Vyanjana.SA, Vyanjana.SSA)

    private class Taddhita(val vowels: Int, vararg val marks: SvaraMark)

    /** The taddhita affixes by their its, with the number of vowels each has in the word: फक् is आयन (7.1.2), ठक् इक (7.3.50). */
    private val taddhitas: Map<String, Taddhita> = buildMap {
        fun put(vararg names: String, vowels: Int, mark: SvaraMark? = null) = names.forEach { put(it, if (mark == null) Taddhita(vowels) else Taddhita(vowels, mark)) }
        put("अञ्", "इञ्", "यञ्", "ण्यञ्", "ष्यञ्", "कन्", vowels = 1, mark = SvaraMark.NNIT)
        put("फञ्", "फिञ्", "ठञ्", "वुञ्", "ढञ्", "खञ्", "छञ्", "इष्ठन्", "ईयसुँन्", "वुन्", "ष्ठन्", vowels = 2, mark = SvaraMark.NNIT)
        put("फक्", "ढक्", "ठक्", "ढक", "ख्यक्", vowels = 2, mark = SvaraMark.TADDHITA_KIT)
        put("यक्", vowels = 1, mark = SvaraMark.TADDHITA_KIT)
        put("च्फञ्", "मात्रच्", "दघ्नच्", "द्वयसच्", "डतमच्", "डतरच्", "आमिनच्", vowels = 2, mark = SvaraMark.TADDHITA_CIT)
        put("लच्", "अच्", "टच्", vowels = 1, mark = SvaraMark.TADDHITA_CIT)
        put("तल्", "तसिल्", "त्रल्", "र्हिल्", "थाल्", vowels = 1, mark = SvaraMark.LIT)
        put("यत्", vowels = 1, mark = SvaraMark.TIT)
        put("मतुप्", "वतुप्", vowels = 1, mark = SvaraMark.PIT_OR_SUP)
        put("तरप्", "तमप्", "कल्पप्", "रूपप्", "तयप्", vowels = 2, mark = SvaraMark.PIT_OR_SUP)
        // No it bears on the accent, so the affix has its own first vowel udātta (3.1.3).
        put("अण्", "ण्य", "य", "त्व", "वति", "क", "विनि", "इनि", "ट्यण्", "डट्", "मट्", "धा", "दा", "शस्", vowels = 1)
        put("छ", "ख", "घ", "तीय", "मयट्", "ईकक्", vowels = 2)
        put("स्नञ्", "नञ्", "व्यन्", "यन्", "ञ्य", vowels = 1, mark = SvaraMark.NNIT)
        put("घन्", "ठन्", "तिकन्", "ईरन्", "ड्वुन्", vowels = 2, mark = SvaraMark.NNIT)
        put("फिन्", "टिठन्", "उकञ्", vowels = 2, mark = SvaraMark.NNIT)
        put("ञ", "ट्लञ्", "ष्कन्", vowels = 1, mark = SvaraMark.NNIT)
        put("ढ्रक्", "आरक्", "ष्फक्", vowels = 2, mark = SvaraMark.TADDHITA_KIT)
        put("कक्", vowels = 1, mark = SvaraMark.TADDHITA_KIT)
        put("ड्वलच्", "ष्ठच्", vowels = 2, mark = SvaraMark.TADDHITA_CIT)
        put("ष्ठल्", vowels = 2, mark = SvaraMark.LIT)
        put("ड्मतुप्", vowels = 1, mark = SvaraMark.PIT_OR_SUP)
        put("ड्य", "णिनि", "तसि", vowels = 1)
        put("ढकञ्", vowels = 3, mark = SvaraMark.NNIT)
        put("ऐरक्", vowels = 2, mark = SvaraMark.TADDHITA_KIT)
        put("त्यक्", vowels = 1, mark = SvaraMark.TADDHITA_KIT)
        put("घच्", "ठच्", "आलच्", "आटच्", "वलच्", "उरच्", "इनच्", "अठच्", "इलच्", "इतच्", "ष्टरच्", "डुपच्", "इमनिच्", vowels = 2, mark = SvaraMark.TADDHITA_CIT)
        put("ईमसच्", vowels = 3, mark = SvaraMark.TADDHITA_CIT)
        put("ट्युल्", vowels = 2, mark = SvaraMark.LIT)
        put("व्यत्", vowels = 1, mark = SvaraMark.TIT)
        put("त्यप्", "मप्", "यप्", vowels = 1, mark = SvaraMark.PIT_OR_SUP)
        put("ठप्", "कुणप्", "चुञ्चुप्", "चणप्", "पाशप्", vowels = 2, mark = SvaraMark.PIT_OR_SUP)
        put("ञ्यङ्", "युस्", "ण", "म", "न", "ना", "रा", "र", "व", "श", "भ", "ति", "ड", "मिनि", "ग्मिनि", "स", "स्न", vowels = 1)
        put("थ्यन्", vowels = 1, mark = SvaraMark.NNIT)
        put("ञिठ", "ईकन्", vowels = 2, mark = SvaraMark.NNIT)
        put("डुलच्", vowels = 2, mark = SvaraMark.TADDHITA_CIT)
        put("डामहच्", vowels = 3, mark = SvaraMark.TADDHITA_CIT)
        put("वुक्", "ढिनुक्", vowels = 2, mark = SvaraMark.TADDHITA_KIT)
        put("यल्", vowels = 1, mark = SvaraMark.LIT)
        put("तातिल्", vowels = 2, mark = SvaraMark.LIT)
        put("ड्यत्", "ण्यत्", vowels = 1, mark = SvaraMark.TIT)
        put("ड्यण्", "डण्", "अ", "डति", "शत्", "त", vowels = 1)
        put("शति", vowels = 2, mark = SvaraMark.TADDHITA_CIT)
        // ऐकागारिकट् has no accent of a ञित् (Kāśikā on 5.1.113).
        put("वय", "इन", "घस्", "इकट्", vowels = 2)
        put("नाञ्", "ञ्यट्", "अन्", vowels = 1, mark = SvaraMark.NNIT)
        put("त्यकन्", vowels = 2, mark = SvaraMark.NNIT)
        put("शालच्", "कटच्", "टीटच्", "नाटच्", "भ्रटच्", "अतसुच्", "आकिनिच्", "अडच्", "वुच्", vowels = 2, mark = SvaraMark.TADDHITA_CIT)
        put("शङ्कटच्", "कुटारच्", vowels = 3, mark = SvaraMark.TADDHITA_CIT)
        put("आच्", "डाच्", vowels = 1, mark = SvaraMark.TADDHITA_CIT)
        put("तिल्", "रिल्", vowels = 1, mark = SvaraMark.LIT)
        put("रिष्टातिल्", vowels = 2, mark = SvaraMark.LIT)
        put("एनप्", vowels = 2, mark = SvaraMark.PIT_OR_SUP)
        put("ब", "तु", "यस्", "आति", "असि", "आ", "त्रा", "साति", vowels = 1)
        put("अस्ताति", "आहि", "टेण्यण्", "चरट्", vowels = 2)
        // The affixes that only a vārttika gives.
        put("सोढच्", "दूसच्", "डिमच्", "गोष्ठच्", "पटच्", "आलुच्", "तैलच्", vowels = 2, mark = SvaraMark.TADDHITA_CIT)
        put("मरीसच्", "गोयुगच्", "षड्गवच्", vowels = 3, mark = SvaraMark.TADDHITA_CIT)
        put("आहञ्", vowels = 2, mark = SvaraMark.NNIT); put("रञ्", "तन्", vowels = 1, mark = SvaraMark.NNIT); put("आरकन्", vowels = 3, mark = SvaraMark.NNIT)
        put("इमप्", "तनप्", vowels = 2, mark = SvaraMark.PIT_OR_SUP); put("त्नप्", vowels = 1, mark = SvaraMark.PIT_OR_SUP)
        put("ल", "णस्", "त्न", "मण्", "डिनि", vowels = 1); put("शाकट", "शाकिन", vowels = 3)
        put("पिञ्ज", "पेज", "एत्य", "ईय", "मीय", "दिनण्", "षेण्यण्", "चालु", "चेलु", "ऊल", "धेय", vowels = 2)
        // 6.1.217 उपोत्तमं रिति.
        put("जातीयर्", vowels = 3, mark = SvaraMark.RIT)
        put("छण्", "छस्", "ढ", "आमिनि", "रूप्य", "एण्य", "देश्य", vowels = 2)
    }

    /**
     * A word [surface] made from [stem] with the taddhita [affix] (its upadeśa, as अण् or ठक्). The its decide: ञ् and न् accent the first vowel (6.1.197), क् and च् the last
     * (6.1.165, 6.1.164), ल् the vowel before the affix (6.1.193), त् gives svarita (6.1.185), प् leaves the stem's accent (3.1.4); otherwise the affix is accented
     * on its first vowel (3.1.3).
     */
    fun taddhita(surface: String, stem: AccentedWord, affix: String): List<AccentedForm> {
        val taddhita = requireNotNull(taddhitas[affix.replace("ँ", "")]) { "The accent of a word in $affix is not worked out." }
        val total = surface.toVarnas().count { it is Svara }
        val first = total - taddhita.vowels
        val carrier = stem.accents.indexOfFirst { it != AccentType.ANUDATTA }
        val stemVowel = stem.surface.toVarnas().last()
        val antodatta = carrier == stem.accents.lastIndex
        val marks = when {
            affix.replace("ँ", "") == "मतुप्" && antodatta && (stemVowel in hrasva || stem.surface == "रै") && stem.surface != "त्रि" -> setOf(SvaraMark.HRASVA_MATUP)
            // यतोऽनावः: a word of two vowels in यत् is accented at the start, save नाव्य.
            affix == "यत्" && total == 2 && stem.surface != "नौ" -> setOf(SvaraMark.DVYAC_YAT)
            else -> taddhita.marks.toSet()
        }
        val state = DerivationState(listOf(DerivationTerm("taddhita", surface, TermKind.PRATIPADIKA)), stage = DerivationStage.FINAL,
            svaraAssignments = listOf(SvaraAssignment(carrier.coerceAtMost(total - 1), stem.accents[carrier], SvaraAssignmentSource.Lexical("stem"))))
        return SvaraWalk.all(state, listOf(SvaraStep(affix, 0, first, total - 1, (first - 1).coerceAtLeast(0), marks))).map { form(surface, it.state, it.applications) }
    }

    /**
     * A compound [surface] of [first], whose accent is known, and [second]. Every accent the rules allow, the default first. It is accented at its end
     * (6.1.223) unless 6.2 says otherwise: a bahuvrīhi keeps the accent of its first member (6.2.1), and so on. [purvapada] says what the first member
     * is, and [senses] what is meant where a sūtra asks for it; the speaker states both. [second] is given as its stem (पति, स्वामिन्), and [secondAccent] is its
     * own accent, for the compounds that keep both (6.2.140, 6.2.141).
     */
    fun compound(surface: String, first: AccentedWord, second: String, type: SamasaType, purvapada: PurvapadaKind? = null, senses: Set<SamasaSense> = emptySet(),
        secondAccent: AccentedWord? = null): List<AccentedForm> {
        val total = surface.toVarnas().count { it is Svara }
        val uttaradi = (total - second.toVarnas().count { it is Svara }).coerceIn(0, total - 1)
        // Where sandhi has joined the two vowels, the last vowel of the first member is the first of the second: गुडोदकम्.
        val purvanta = (first.accents.size - 1).coerceAtMost(total - 1).let { if (first.accents.size > uttaradi) uttaradi else it }
        return compound(surface, first, type, purvapada, SamasaSvara(first.surface, second, type, purvanta, uttaradi, purvapada?.name, senses,
            firstAccents = accented(first), secondAccents = secondAccent?.let(::accented).orEmpty().map { it + uttaradi }))
    }

    /**
     * The accent of the [word] that the Uṇādi [sutra] makes. The affix decides, as with any kṛt affix: न् or ञ् accents the first vowel (6.1.197), च् the last (6.1.163),
     * ल् the vowel before the affix (6.1.193), प् leaves the root's (3.1.4), and any other affix has its own first vowel udātta (3.1.3). Where the sūtra names the
     * udātta itself (4.136 सखि), that stands. After an upapada the kṛt word keeps its accent (6.2.139), and after नञ् the first vowel has it (6.2.2).
     * A feminine in ई is worked out only where the its of the affix say which ई it is: ङीष् after षित् (4.1.41), ङीप् after टित् (4.1.15). Null where that, or which of two affixes the word has, is not said.
     */
    fun unadi(sutra: dev.panini.unadipatha.UnadiSutra, word: dev.panini.unadipatha.UnadiWord): AccentedForm? {
        fun vowels(sounds: List<dev.panini.shiksha.Varna>) = sounds.count { it is Svara }
        val affix = sutra.match(word)
        val its = affix.itMarkers
        val total = vowels(word.form.toVarnas())
        val state = DerivationState(listOf(DerivationTerm("unadi", word.form, TermKind.PRATIPADIKA)), stage = DerivationStage.FINAL)
        fun settled(steps: List<SvaraStep>) = SvaraWalk.all(state, steps).first().let { form(word.form, it.state, it.applications) }
        word.udatta?.let { at -> return settled(listOf(SvaraStep(affix.pratyaya, 0, at, at, at - 1, emptySet(), prescribedBy = "3.3.1"))) }
        // तृन्तृचौ of 2.94 and 2.95: the text does not say which of the two makes the word, and they differ in accent.
        if (word.affix == null && ',' in sutra.pratyaya) return null
        // The vowels of the upapada stand before the kṛt word, whose own count is that of its derivation.
        val own = if (word.before == null) total else vowels(dev.panini.unadipatha.UnadiDerivationEngine.derive(sutra, word).final.surface.toVarnas()).coerceAtMost(total)
        val start = total - own
        val affixVowels = vowels(affix.pratyayaSurfaceVarnas).coerceAtMost(own)
        val first = total - affixVowels
        val steps = mutableListOf(SvaraStep(word.rootText, start, start, (first - 1).coerceAtLeast(start), start - 1, setOf(SvaraMark.DHATU)))
        if (affixVowels > 0) steps += SvaraStep(affix.pratyaya, start, first, total - 1, (first - 1).coerceAtLeast(start), when {
            // चित् by a statement of its own is stronger than the न् of the affix: कुमार (3.138).
            ItMarker.CIT in its || ItMarker.C in its -> setOf(SvaraMark.CIT)
            ItMarker.N in its || ItMarker.NYIT in its -> setOf(SvaraMark.NNIT)
            ItMarker.LIT in its -> setOf(SvaraMark.LIT)
            ItMarker.P in its -> setOf(SvaraMark.PIT_OR_SUP)
            else -> emptySet()
        }) else if (ItMarker.N in its || ItMarker.NYIT in its) steps += SvaraStep(affix.pratyaya, start, start, total - 1, start, setOf(SvaraMark.NNIT))
        if (sutra.niFormed(word)) when {
            ItMarker.SH in its -> steps += SvaraStep("ङीष्", start, total - 1, total - 1, (total - 2).coerceAtLeast(start), emptySet())
            // 6.1.161: the udātta अ that 6.4.148 drops before ङीप् leaves its accent to the ई.
            ItMarker.T in its -> steps += SvaraStep("ङीप्", start, total - 1, total - 1, (total - 2).coerceAtLeast(start), setOf(SvaraMark.PIT_OR_SUP))
            else -> return null
        }
        if (word.before in setOf("अ", "अन्")) return compound(word.form, AccentedWord.of("अ", 0), SamasaType.NAN_TATPURUSA)
        return settled(steps)
    }

    private fun accented(word: AccentedWord): List<Int> = word.accents.indices.filter { word.accents[it] != AccentType.ANUDATTA }

    /** A compound of which only the first member is given: the general rules 6.1.223, 6.2.1, 6.2.2 and 6.2.172. */
    fun compound(surface: String, first: AccentedWord, type: SamasaType, purvapada: PurvapadaKind? = null): AccentedForm =
        compound(surface, first, type, purvapada, null).first()

    private fun compound(surface: String, first: AccentedWord, type: SamasaType, purvapada: PurvapadaKind?, members: SamasaSvara?): List<AccentedForm> {
        val total = surface.toVarnas().count { it is Svara }
        val mark = when {
            type == SamasaType.BAHUVRIHI && first.surface in setOf("अ", "अन्", "न", "नञ्", "सु") -> SvaraMark.NAN_SU_BAHUVRIHI
            type == SamasaType.BAHUVRIHI -> SvaraMark.BAHUVRIHI
            // 6.2.2 does not name a first member in the fourth case; 6.2.43–6.2.45 do.
            type == SamasaType.NAN_TATPURUSA || purvapada != null && purvapada != PurvapadaKind.CATURTHI -> SvaraMark.TATPURUSHA_PRAKRTI
            else -> SvaraMark.SAMASA
        }
        val state = DerivationState(listOf(DerivationTerm("samasa", surface, TermKind.PRATIPADIKA)), stage = DerivationStage.FINAL)
        val carrier = first.accents.indexOfFirst { it != AccentType.ANUDATTA }
        // A first member with an independent svarita keeps that (आ॒र्य॑ब्राह्मणः); the sūtras speak of both (6.2.1: स्वर उदात्ते स्वरिते वा वर्तते).
        val svarita = first.accents.getOrNull(carrier) == AccentType.SVARITA
        val step = SvaraStep("समास", 0, 0, total - 1, carrier, setOf(mark), samasa = members)
        return SvaraWalk.all(state, listOf(step)).map { accented ->
            val kept = svarita && accented.state.svaraAssignments.any { it.vowelIndex == carrier && it.accent == AccentType.UDATTA }
            val settled = if (!kept) accented.state else accented.state.copy(svaraAssignments = accented.state.svaraAssignments.map { if (it.vowelIndex == carrier) it.copy(accent = AccentType.SVARITA) else it })
            form(surface, settled, accented.applications)
        }
    }
}
