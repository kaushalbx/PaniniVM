package dev.panini.ashtadhyayi

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Where [number] stands in the Aṣṭādhyāyī: 4.2.60 of `vartika:4.2.60:vidya-lakshana`. */
internal fun placeOf(number: String) = number.removePrefix("vartika:").substringBefore(':')

/** The source of [number], when it is a vārttika's. */
internal fun vartikaSource(number: String, text: String): SutraSource? = if (!number.startsWith("vartika:")) null else placeOf(number).let {
    SutraSource.Vartika(it, text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/${it.first()}/$it.htm") }

/**
 * A sūtra of 4.1.76–5.4 that gives a taddhita affix in a sense the speaker states ([DerivationalContext.requestedMeaning]).
 *
 * [general]: the sūtra that names the sense and takes the affix of its adhikāra (4.1.83 अण्, 4.4.1 ठक्, 4.4.75 यत्, 5.1.1 छ, 5.1.18 ठञ्); it gives way to
 * every sūtra that names its own stem. [vibhasha]: such a sūtra leaves the general affix as the other option.
 */
abstract class TaddhitaAffixSutra(
    number: String, text: String, hindi: String,
    val senses: Set<DerivationalMeaning>,
    val affixes: List<String>,
    private val general: Boolean = false,
    private val vibhasha: Boolean = false,
    blocks: Set<String> = emptySet(),
    /** The sūtra also teaches that the affix may go by लुक् (लुक् च): एकधुर beside एकधुरीण. */
    private val lukToo: Boolean = false,
    /** A vārttika quoted under a heading whose senses are not its own (तीयादीकक् स्वार्थे under 4.2.8): the heading does not govern it. */
    val ungoverned: Boolean = false,
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindi,
    type = if (vibhasha) SutraType.VIBHASHA else if (general) SutraType.UTSARGA else SutraType.APAVADA,
    chapter = placeOf(number).substringBefore('.').toInt(), pada = placeOf(number).split('.')[1].toInt(), optional = vibhasha || lukToo,
    kramaValue = placeOf(number).split('.').let { (a, p, n) -> a.toInt() * 100000 + p.toInt() * 10000 + n.toInt() },
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    priority = if (general) SutraPriority.UTSARGA else SutraPriority.APAVADA,
    // The sūtra that names the sense gives way to one that names its own stem (येन नाप्राप्ते).
    blocks = (if (lukToo) TaddhitaLuk.stemRules else emptySet()) + if (general) blocks else blocks + senses.mapNotNull(TaddhitaArtha.namedBy::get) - number,
), DerivationSutra {

    override val source: SutraSource? get() = vartikaSource(number, text) ?: super.source

    /** Whether the sūtra is about this stem; the sense is already settled. */
    protected open fun applies(stem: DerivationTerm, state: DerivationState): Boolean = true

    /** The sūtra names this stem, so a wider one of the same sense leaves it alone, declined or not. */
    internal fun teaches(stem: DerivationTerm, state: DerivationState) = applies(stem, state)

    /** The affixes for this stem, each a form of its own. */
    protected open fun affixesFor(stem: DerivationTerm, state: DerivationState): List<String> = affixes

    /** Whether the option is open to this stem: where the sūtra is taught beside another for some of its stems only. */
    protected open fun declinable(stem: DerivationTerm): Boolean = true

    /** A change the sūtra makes to the stem or affix along with giving the affix. */
    protected open fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm): DerivationState =
        // 6.3.50 हृदयस्य हृल्लेखयदण्लासेषु: हृद्य, हार्द.
        if (stem.surface == "हृदय" && affix.upadesha in setOf("यत्", "अण्")) state.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, "हृद्".toVarnas(), emptyMap(), "6.3.50") else state

    /** The word is feminine by usage, as a collective in य is (पाश्या); it is given with its feminine affix, as तल् is. */
    protected open val feminine: Boolean get() = false

    /** The whole stem gives place to [other], as a sūtra teaches along with its affix. */
    protected fun DerivationState.stemBecomes(stem: DerivationTerm, other: String) =
        replaceTermVarnaRange(stem.id, 0, stem.varnas.size, other.toVarnas(), emptyMap(), sutra)

    /** The stem gains [sounds] at its end, in place of its last [dropping] sounds. */
    protected fun DerivationState.stemGains(stem: DerivationTerm, vararg sounds: Varna, dropping: Int = 0) =
        if (dropping > 0) replaceTermVarnaRange(stem.id, stem.varnas.size - dropping, dropping, sounds.toList(), emptyMap(), sutra)
        else replaceTermVarnaRange(stem.id, stem.varnas.lastIndex, 1, listOf(stem.varnas.last()) + sounds, mapOf(0 to 0), sutra)

    private fun stem(state: DerivationState): DerivationTerm? {
        if (!state.isOneOf(senses) || state.context.rupa.vibhakti != null) return null
        if (state.allEffectiveTerms.any { it.kind == TermKind.PRATYAYA || it.kind == TermKind.DHATU }) return null
        return state.terms.singleOrNull { it.kind == TermKind.PRATIPADIKA }?.takeIf { applies(it, state) }
    }

    /** The affix of this sūtra that may go by लुक्. */
    protected open fun loses(affix: DerivationTerm): Boolean = lukToo

    private fun lost(state: DerivationState) = if (!lukToo || number in state.appliedSutras && state.terms.size < 2) null
        else state.newTaddhita()?.second?.takeIf { it.createdBySutra == number && !it.itProcessingPending && loses(it) }

    override fun matches(context: DerivationState) = stem(context) != null || lost(context) != null

    override val hasAlternatives: Boolean get() = optional || lukToo || affixes.size > 1

    override fun apply(context: DerivationState) = applyAll(context).first { it.applied }

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        lost(state)?.let { affix -> return listOf(DerivationChange(state, "$number: the affix stays.", applied = false),
            DerivationChange(state.elideTaddhita(affix, number), "$number elides ${affix.upadesha}.")) }
        val stem = requireNotNull(stem(state))
        val given = affixesFor(stem, state).map { affix ->
            // A word in तल् is feminine (तलन्तः): ता, as 5.1.119 gives it.
            val inFeminine = if (affix == "तल्") "ता" else if (feminine) mapOf("य" to "या", "त्र" to "त्रा", "कट्यच्" to "कट्या", "इनि" to "इनी", "वुन्" to "इका").getValue(affix) else null
            val term = if (inFeminine != null) DerivationTerm("taddhita", inFeminine, TermKind.PRATYAYA, upadesha = affix, createdBySutra = number)
                else DerivationTerm("taddhita", when (affix) { "टिठन्" -> "ट्ठन्"; "ष्टरच्" -> "ष्तरच्"; "षेण्यण्" -> "षेन्यण्"; else -> affix }, TermKind.PRATYAYA, upadesha = affix, createdBySutra = number,
                    itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
            DerivationChange(shape(state.addTerm(term), stem, term).withSamjnas(setOf(SamjnaAssignment(term.id, Samjna.TADDHITA)))
                .copy(stage = DerivationStage.PRATYAYA_SELECTED), "$number introduces $affix after ${stem.surface}.")
        }
        return if (vibhasha && declinable(stem)) given + DerivationChange(state, "$number declined: the general affix.", applied = false) else given
    }
}

/** An adhikāra that names the affix of every sense up to a limit (4.1.83 अण्, 4.4.1 ठक् …). */
abstract class TaddhitaAdhikaraSutra(number: String, text: String, hindi: String, limit: Int, private val senses: Set<DerivationalMeaning>) :
    Sutra<DerivationState, DerivationChange>(
        number = number, text = text, hindiExplanation = hindi, type = SutraType.ADHIKARA,
        chapter = number.substringBefore('.').toInt(), pada = number.split('.')[1].toInt(), optional = false,
        kramaValue = number.split('.').let { (a, p, n) -> a.toInt() * 100000 + p.toInt() * 10000 + n.toInt() },
        role = SutraRole.Adhikara(limit), action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION,
    ), DerivationSutra {
    override fun matches(context: DerivationState) = number !in context.activeAdhikaras && context.context.requestedMeaning in senses

    override fun apply(context: DerivationState) = DerivationChange(
        context.copy(activeAdhikaras = context.activeAdhikaras + number), "$number governs the affix of this sense.")
}

/** The senses of the taddhita sections, by the affix that is general in them. */
internal object TaddhitaArtha {
    /** The sūtra that names each sense. */
    val namedBy: Map<DerivationalMeaning, String> = mapOf(
        DerivationalMeaning.APATYA to "4.1.92",
        DerivationalMeaning.RAKTA to "4.2.1",
        DerivationalMeaning.NAKSHATRA_KALA to "4.2.3",
        DerivationalMeaning.DRSHTA_SAMA to "4.2.7",
        DerivationalMeaning.PARIVRTA to "4.2.10",
        DerivationalMeaning.UDDHRTA to "4.2.14",
        DerivationalMeaning.SAMSKRTA_BHAKSHA to "4.2.16",
        DerivationalMeaning.PAURNAMASI to "4.2.21",
        DerivationalMeaning.DEVATA to "4.2.24",
        DerivationalMeaning.SAMUHA to "4.2.37",
        DerivationalMeaning.ADHYAYANA_VEDANA to "4.2.59",
        DerivationalMeaning.JATA to "4.3.25",
        DerivationalMeaning.SAMBHUTA to "4.3.41",
        DerivationalMeaning.TATRA_BHAVA to "4.3.53",
        DerivationalMeaning.VYAKHYANA to "4.3.66",
        DerivationalMeaning.TATAH_AGATA to "4.3.74",
        DerivationalMeaning.PRABHAVATI to "4.3.83",
        DerivationalMeaning.GACCHATI to "4.3.85",
        DerivationalMeaning.ABHINISHKRAMATI to "4.3.86",
        DerivationalMeaning.ADHIKRTYA_KRTA to "4.3.87",
        DerivationalMeaning.SO_ASYA_NIVASA to "4.3.89",
        DerivationalMeaning.PROKTA to "4.3.101",
        DerivationalMeaning.UPAJNATA to "4.3.115",
        DerivationalMeaning.KRTA_GRANTHA to "4.3.116",
        DerivationalMeaning.TASYEDAM to "4.3.120",
        DerivationalMeaning.VIKARA to "4.3.134",
        DerivationalMeaning.DIVYATI to "4.4.2",
        DerivationalMeaning.SAMSKRTA to "4.4.3",
        DerivationalMeaning.TARATI to "4.4.5",
        DerivationalMeaning.CARATI to "4.4.8",
        DerivationalMeaning.SAMSRSHTA to "4.4.22",
        DerivationalMeaning.UNCHATI to "4.4.32",
        DerivationalMeaning.RAKSHATI to "4.4.33",
        DerivationalMeaning.HANTI to "4.4.35",
        DerivationalMeaning.PANYA to "4.4.51",
        DerivationalMeaning.SHILPA to "4.4.55",
        DerivationalMeaning.PRAHARANA to "4.4.57",
        DerivationalMeaning.SHILA to "4.4.61",
        DerivationalMeaning.NIYUKTA to "4.4.69",
        DerivationalMeaning.VIDHYATI to "4.4.83",
        DerivationalMeaning.TATRA_SADHU to "4.4.98",
        DerivationalMeaning.HITA to "5.1.5",
        DerivationalMeaning.TADARTHA to "5.1.12",
        DerivationalMeaning.KRITA to "5.1.37",
        DerivationalMeaning.ARHATI to "5.1.63",
        DerivationalMeaning.NIRVRTTA to "5.1.79",
        DerivationalMeaning.ADHISHTADI to "5.1.80",
        DerivationalMeaning.PRAYOJANA to "5.1.109",
        DerivationalMeaning.TASYA_BHAVA to "5.1.119",
        DerivationalMeaning.MATVARTHA to "5.2.94",
        DerivationalMeaning.VITTA to "5.2.26",
        DerivationalMeaning.VISHAYA_DESE to "4.2.52",
        DerivationalMeaning.PRAGATHA to "4.2.55",
        DerivationalMeaning.SANGRAMA to "4.2.56",
        DerivationalMeaning.KRIDA to "4.2.57",
        DerivationalMeaning.SADHU_PUSHPYAT to "4.3.43",
        DerivationalMeaning.VYAHARATI_MRGA to "4.3.51",
        DerivationalMeaning.SODHA to "4.3.52",
        DerivationalMeaning.AVAKRAYA to "4.4.50",
        DerivationalMeaning.ADHYAYANE_VRTTA to "4.4.63",
        DerivationalMeaning.SYAT to "5.1.16",
        DerivationalMeaning.AMSHA_VASNA to "5.1.56",
        DerivationalMeaning.ASYA_PARIMANA to "5.1.57",
        DerivationalMeaning.PARIJAYYA to "5.1.93",
        DerivationalMeaning.BRAHMACARYA to "5.1.94",
        DerivationalMeaning.DAKSHINA to "5.1.95",
        DerivationalMeaning.PHALA to "4.3.134",
        DerivationalMeaning.GOTRA to "4.1.92",
        DerivationalMeaning.YUVAN_APATYA to "4.1.92",
        DerivationalMeaning.ABHIJANA to "4.3.90",
        DerivationalMeaning.ISHVARA to "5.1.42",
        DerivationalMeaning.ASMIN_ASTI_DESHA to "4.2.67",
        DerivationalMeaning.NIRVRTTA_DESHA to "4.2.68",
        DerivationalMeaning.NIVASA_DESHA to "4.2.69",
        DerivationalMeaning.ADURABHAVA to "4.2.70",
        DerivationalMeaning.PRAYABHAVA to "4.3.39",
        DerivationalMeaning.KRTA_LABDHA to "4.3.38",
        DerivationalMeaning.UPTA to "4.3.44",
        DerivationalMeaning.DEYA_RNA to "4.3.47",
        DerivationalMeaning.BHAKTI to "4.3.95",
        DerivationalMeaning.EKADIK to "4.3.112",
        DerivationalMeaning.KRTA_SAMJNA to "4.3.117",
        DerivationalMeaning.UPASIKTA to "4.4.26",
        DerivationalMeaning.PRAYACCHATI_GARHYAM to "4.4.30",
        DerivationalMeaning.DHARMYA to "4.4.47",
        DerivationalMeaning.HITA_BHAKSHA to "4.4.65",
        DerivationalMeaning.DIYATE_NIYUKTAM to "4.4.66",
        DerivationalMeaning.ADHYAYIN to "4.4.71",
        DerivationalMeaning.NIMITTA to "5.1.38",
        DerivationalMeaning.VAPA to "5.1.45",
        DerivationalMeaning.SAMBHAVATI_PACATI to "5.1.52",
        DerivationalMeaning.TATRA_DIYATE to "5.1.96",
        DerivationalMeaning.SAMPADIN to "5.1.99",
        DerivationalMeaning.HRASVA to "5.3.86",
        DerivationalMeaning.PRATIKRTI to "5.3.96",
        DerivationalMeaning.PRASHASTA to "5.3.66",
        DerivationalMeaning.SUKTA_SAMAN to "5.2.59",
        DerivationalMeaning.ADHYAYA_ANUVAKA to "5.2.59",
        DerivationalMeaning.PRAYENA_ANNA to "5.2.82",
        DerivationalMeaning.PRAKARAVACANA to "5.3.69",
        DerivationalMeaning.NITI to "5.3.77",
    )
    /** 4.2.1–4.2.91. */
    val raktadi = setOf(DerivationalMeaning.RAKTA, DerivationalMeaning.NAKSHATRA_KALA, DerivationalMeaning.DRSHTA_SAMA,
        DerivationalMeaning.PARIVRTA, DerivationalMeaning.UDDHRTA, DerivationalMeaning.SAMSKRTA_BHAKSHA, DerivationalMeaning.PAURNAMASI,
        DerivationalMeaning.DEVATA, DerivationalMeaning.SAMUHA, DerivationalMeaning.ADHYAYANA_VEDANA,
        DerivationalMeaning.APURVA_VACANA, DerivationalMeaning.SHAYITR_VRATA, DerivationalMeaning.BHRATR_ARTHA, DerivationalMeaning.PITR_ARTHA, DerivationalMeaning.VISHAYA_DESE,
        DerivationalMeaning.PRAGATHA, DerivationalMeaning.SANGRAMA, DerivationalMeaning.KRIDA, DerivationalMeaning.ASYAM_KRIYA, DerivationalMeaning.DUGDHA, DerivationalMeaning.NISHPHALA)
    /** 4.2.67–4.2.70, the four senses of a place-name. */
    val caturartha = setOf(DerivationalMeaning.ASMIN_ASTI_DESHA, DerivationalMeaning.NIRVRTTA_DESHA, DerivationalMeaning.NIVASA_DESHA, DerivationalMeaning.ADURABHAVA)
    /** 4.2.92 शेषे: 4.3.25–4.3.133. */
    val shaishika = setOf(DerivationalMeaning.JATA, DerivationalMeaning.SAMBHUTA, DerivationalMeaning.TATRA_BHAVA, DerivationalMeaning.VYAKHYANA,
        DerivationalMeaning.TATAH_AGATA, DerivationalMeaning.PRABHAVATI, DerivationalMeaning.GACCHATI, DerivationalMeaning.ABHINISHKRAMATI,
        DerivationalMeaning.ADHIKRTYA_KRTA, DerivationalMeaning.SO_ASYA_NIVASA, DerivationalMeaning.PROKTA, DerivationalMeaning.UPAJNATA,
        DerivationalMeaning.KRTA_GRANTHA, DerivationalMeaning.TASYEDAM, DerivationalMeaning.ABHIJANA,
        DerivationalMeaning.KRTA_LABDHA, DerivationalMeaning.PRAYABHAVA, DerivationalMeaning.UPTA, DerivationalMeaning.DEYA_RNA, DerivationalMeaning.BHAKTI,
        DerivationalMeaning.EKADIK, DerivationalMeaning.KRTA_SAMJNA,
        DerivationalMeaning.SADHU_PUSHPYAT, DerivationalMeaning.VYAHARATI_MRGA, DerivationalMeaning.SODHA)
    /** 4.1.83 प्राग्दीव्यतोऽण्. */
    val pragdivyatiya = raktadi + caturartha + shaishika + DerivationalMeaning.VIKARA + DerivationalMeaning.AVAYAVA_ARTHA + DerivationalMeaning.PHALA
    /** The senses that stand after 4.1.87's limit, or that no such affix has. */
    val notBeforeBhavana = setOf(DerivationalMeaning.IVA, DerivationalMeaning.TULYA_KRIYA, DerivationalMeaning.ARHA, DerivationalMeaning.TASYA_BHAVA, DerivationalMeaning.BHAVANA_KSHETRA,
        DerivationalMeaning.SAMJATA, DerivationalMeaning.PRAMANA, DerivationalMeaning.PARIMANA, DerivationalMeaning.MATVARTHA, DerivationalMeaning.YAPYA, DerivationalMeaning.PRASHASTA,
        DerivationalMeaning.ISHADASAMAPTI, DerivationalMeaning.VIBHAJYA, DerivationalMeaning.ATISHAYANA) +
        // 5.2.4 to the end of 5.4: these stand after one another in the list of senses.
        DerivationalMeaning.entries.filter { it.ordinal > DerivationalMeaning.ISHADASAMAPTI.ordinal }
    /** 4.4.1 प्राग्वहतेष्ठक्. */
    val pragvahatiya = setOf(DerivationalMeaning.DIVYATI, DerivationalMeaning.SAMSKRTA, DerivationalMeaning.TARATI, DerivationalMeaning.CARATI,
        DerivationalMeaning.SAMSRSHTA, DerivationalMeaning.UNCHATI, DerivationalMeaning.RAKSHATI, DerivationalMeaning.HANTI,
        DerivationalMeaning.DHARMAM_CARATI, DerivationalMeaning.PANYA, DerivationalMeaning.SHILPA, DerivationalMeaning.PRAHARANA,
        DerivationalMeaning.MATI, DerivationalMeaning.SHILA, DerivationalMeaning.NIYUKTA, DerivationalMeaning.NIRVRTTA,
        DerivationalMeaning.HARATI, DerivationalMeaning.UPASIKTA, DerivationalMeaning.VARTATE, DerivationalMeaning.PRAYACCHATI_GARHYAM, DerivationalMeaning.KAROTI,
        DerivationalMeaning.DHAVATI, DerivationalMeaning.GRHNATI, DerivationalMeaning.ETI, DerivationalMeaning.SAMAVAITI, DerivationalMeaning.PASHYATI,
        DerivationalMeaning.DHARMYA, DerivationalMeaning.HITA_BHAKSHA, DerivationalMeaning.DIYATE_NIYUKTAM, DerivationalMeaning.ADHYAYIN, DerivationalMeaning.VYAVAHARATI,
        DerivationalMeaning.VASATI, DerivationalMeaning.JIVATI, DerivationalMeaning.AVAKRAYA, DerivationalMeaning.ADHYAYANE_VRTTA)
    /** 4.4.75 प्राग्घिताद्यत्. */
    val pragghitiya = setOf(DerivationalMeaning.VAHATI, DerivationalMeaning.VIDHYATI, DerivationalMeaning.LABDHA,
        DerivationalMeaning.ANAPETA, DerivationalMeaning.PRIYA, DerivationalMeaning.TATRA_SADHU, DerivationalMeaning.VASATI,
        DerivationalMeaning.GATA, DerivationalMeaning.DRSHYA, DerivationalMeaning.AVARHIN, DerivationalMeaning.SAMYUKTA, DerivationalMeaning.TARYADI,
        DerivationalMeaning.NIRMITA, DerivationalMeaning.BANDHANA_MANTRA, DerivationalMeaning.KARANA_JALPA_KARSHA, DerivationalMeaning.SHAYITA,
        DerivationalMeaning.DHENU_BANDHA, DerivationalMeaning.DATTA, DerivationalMeaning.BHAGA_KARMAN, DerivationalMeaning.HANANI, DerivationalMeaning.PRASHASYA_ARTHA,
        DerivationalMeaning.ISHTAKA, DerivationalMeaning.PURVAIH_KRTA, DerivationalMeaning.SAMMITA, DerivationalMeaning.KARA)
    /** 5.1.1 प्राक् क्रीताच्छः. */
    val prakkritiya = setOf(DerivationalMeaning.HITA, DerivationalMeaning.TADARTHA, DerivationalMeaning.SYAT)
    /** 5.1.19 आर्हात्: ठक्, and ठञ् after गोपुच्छ, a number or a measure. */
    val arhiya = setOf(DerivationalMeaning.KRITA, DerivationalMeaning.VIDITA, DerivationalMeaning.ARHATI,
        DerivationalMeaning.NIMITTA, DerivationalMeaning.ISHVARA, DerivationalMeaning.VAPA, DerivationalMeaning.ASMIN_DIYATE, DerivationalMeaning.HARATI_VAHATI,
        DerivationalMeaning.SAMBHAVATI_PACATI, DerivationalMeaning.AMSHA_VASNA, DerivationalMeaning.ASYA_PARIMANA)
    /** 5.3.70 प्रागिवात्कः. */
    val pragiviya = setOf(DerivationalMeaning.AJNATA, DerivationalMeaning.KUTSITA, DerivationalMeaning.KUTSITA_SAMJNA, DerivationalMeaning.ANUKAMPA, DerivationalMeaning.NITI, DerivationalMeaning.ALPA, DerivationalMeaning.HRASVA, DerivationalMeaning.TANUTVA, DerivationalMeaning.NIRDHARANA_DVAYOH, DerivationalMeaning.NIRDHARANA_BAHUNAM, DerivationalMeaning.AVAKSHEPANA)
    /** 5.1.18 प्राग्वतेष्ठञ्. */
    val pragvatiya = arhiya + setOf(DerivationalMeaning.NIRVRTTA, DerivationalMeaning.ADHISHTADI, DerivationalMeaning.PRAYOJANA,
        DerivationalMeaning.NIMITTA, DerivationalMeaning.ISHVARA, DerivationalMeaning.VAPA, DerivationalMeaning.ASMIN_DIYATE, DerivationalMeaning.HARATI_VAHATI,
        DerivationalMeaning.SAMBHAVATI_PACATI, DerivationalMeaning.VARTAYATI, DerivationalMeaning.APANNA, DerivationalMeaning.YATI, DerivationalMeaning.NITYAM_YATI,
        DerivationalMeaning.VAYASI, DerivationalMeaning.TATRA_DIYATE, DerivationalMeaning.SAMPADIN, DerivationalMeaning.TASMAI_PRABHAVATI, DerivationalMeaning.PRAPTAM,
        DerivationalMeaning.PRAKRSHTA,
        DerivationalMeaning.PACYANTE, DerivationalMeaning.PARIJAYYA, DerivationalMeaning.BRAHMACARYA, DerivationalMeaning.DAKSHINA, DerivationalMeaning.ADYANTA)
}

/** 1.1.73 वृद्धिर्यस्याचामादिस्तद् वृद्धम् and 1.1.74 त्यदादीनि च. */
internal fun DerivationTerm.isVrddhaStem(): Boolean =
    dev.panini.ashtadhyayi.adhyaya1.pada1.VrddhirYasyacamadisSutra.names(varnas) || dev.panini.ashtadhyayi.adhyaya1.pada1.TyadadiniCaSutra.names(surface)

internal fun DerivationTerm.isIn(vararg stems: String) = surface in stems
internal fun DerivationTerm.endsWith(member: String) = varnas.size > member.toVarnas().size && varnas.takeLast(member.toVarnas().size) == member.toVarnas()
internal fun DerivationTerm.inGana(index: Int) = dev.panini.ganapatha.GanaPatha.isEligibleMember(index, surface, lexicalUses)
/** The stem ends in an affix of 4.1.92–4.1.161 (गार्ग्य, दाक्षि, औपगव). */
internal fun DerivationTerm.isGotra() = madeWith("यञ्", "अञ्", "इञ्", "फक्", "फञ्", "च्फञ्", "अण्", "ढक्", "फिञ्", "फिन्", "ण्य", "ञ्य")
/** कोपध: क् stands before the last sound. */
internal fun DerivationTerm.isKopadha() = varnas.getOrNull(varnas.size - 2) == Vyanjana.KA
/** 5.1.28 अध्यर्धपूर्वद्विगोः. */
internal fun DerivationTerm.isAdhyardhaOrDvigu(state: DerivationState) = state.says(DerivationalEnvironment.DVIGU) || varnas.size > 6 && varnas.take(5) == "अध्यर्ध".toVarnas().take(5)
internal val striAffixes = setOf("टाप्", "डाप्", "चाप्", "ङीप्", "ङीष्", "ङीन्", "ऊङ्", "ति")
/** 1.1.23 …वतु…: numbers in वतुँप्. */
private val inVatu = setOf("यावत्", "तावत्", "एतावत्", "कियत्", "इयत्")
internal fun DerivationTerm.svaraCount() = varnas.count { it is Svara }
internal fun DerivationState.says(environment: DerivationalEnvironment) = context.has(environment)
/** 1.1.23 बहुगणवतुडति संख्या, with the numerals themselves. */
internal fun DerivationTerm.isSankhya() = surface in setOf("बहु", "गण", "कति", "एक", "द्वि", "त्रि", "चतुर्", "पञ्चन्", "षष्", "सप्तन्", "अष्टन्", "नवन्", "दशन्",
    "एकादशन्", "द्वादशन्", "विंशति", "त्रिंशत्", "चत्वारिंशत्", "पञ्चाशत्", "षष्टि", "सप्तति", "अशीति", "नवति", "शत", "सहस्र") || surface in inVatu
