package dev.panini.ashtadhyayi

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * A sūtra of 4.1.76–5.4 that gives a taddhita affix in a sense the speaker states ([DerivationalContext.requestedMeaning]).
 *
 * [general]: the sūtra that names the sense and takes the affix of its adhikāra (4.1.83 अण्, 4.4.1 ठक्, 4.4.75 यत्, 5.1.1 छ, 5.1.18 ठञ्); it gives way to
 * every sūtra that names its own stem. [vibhasha]: such a sūtra leaves the general affix as the other option.
 */
abstract class TaddhitaAffixSutra(
    number: String, text: String, hindi: String,
    val senses: Set<DerivationalMeaning>,
    private val affixes: List<String>,
    private val general: Boolean = false,
    vibhasha: Boolean = false,
    blocks: Set<String> = emptySet(),
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindi,
    type = if (vibhasha) SutraType.VIBHASHA else if (general) SutraType.UTSARGA else SutraType.APAVADA,
    chapter = number.substringBefore('.').toInt(), pada = number.split('.')[1].toInt(), optional = vibhasha,
    kramaValue = number.split('.').let { (a, p, n) -> a.toInt() * 100000 + p.toInt() * 10000 + n.toInt() },
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    priority = if (general) SutraPriority.UTSARGA else SutraPriority.APAVADA,
    // The sūtra that names the sense gives way to one that names its own stem (येन नाप्राप्ते).
    blocks = if (general) blocks else blocks + senses.mapNotNull(TaddhitaArtha.namedBy::get),
), DerivationSutra {

    /** Whether the sūtra is about this stem; the sense is already settled. */
    protected open fun applies(stem: DerivationTerm, state: DerivationState): Boolean = true

    /** The sūtra names this stem, so a wider one of the same sense leaves it alone, declined or not. */
    internal fun teaches(stem: DerivationTerm, state: DerivationState) = applies(stem, state)

    /** The affixes for this stem, each a form of its own. */
    protected open fun affixesFor(stem: DerivationTerm, state: DerivationState): List<String> = affixes

    /** A change the sūtra makes to the stem or affix along with giving the affix. */
    protected open fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm): DerivationState = state

    private fun stem(state: DerivationState): DerivationTerm? {
        if (state.context.requestedMeaning !in senses || state.context.rupa.vibhakti != null) return null
        if (state.allEffectiveTerms.any { it.kind == TermKind.PRATYAYA || it.kind == TermKind.DHATU }) return null
        return state.terms.singleOrNull { it.kind == TermKind.PRATIPADIKA }?.takeIf { applies(it, state) }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override val hasAlternatives: Boolean get() = optional || affixes.size > 1

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val stem = requireNotNull(stem(state))
        val given = affixesFor(stem, state).map { affix ->
            // A word in तल् is feminine (तलन्तः): ता, as 5.1.119 gives it.
            val term = if (affix == "तल्") DerivationTerm("taddhita", "ता", TermKind.PRATYAYA, upadesha = affix, createdBySutra = number)
                else DerivationTerm("taddhita", affix, TermKind.PRATYAYA, upadesha = affix, createdBySutra = number,
                    itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
            DerivationChange(shape(state.addTerm(term), stem, term).withSamjnas(setOf(SamjnaAssignment(term.id, Samjna.TADDHITA)))
                .copy(stage = DerivationStage.PRATYAYA_SELECTED), "$number introduces $affix after ${stem.surface}.")
        }
        return if (optional) given + DerivationChange(state, "$number declined: the general affix.", applied = false) else given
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
    )
    /** 4.2.1–4.2.91. */
    val raktadi = setOf(DerivationalMeaning.RAKTA, DerivationalMeaning.NAKSHATRA_KALA, DerivationalMeaning.DRSHTA_SAMA,
        DerivationalMeaning.PARIVRTA, DerivationalMeaning.UDDHRTA, DerivationalMeaning.SAMSKRTA_BHAKSHA, DerivationalMeaning.PAURNAMASI,
        DerivationalMeaning.DEVATA, DerivationalMeaning.SAMUHA, DerivationalMeaning.ADHYAYANA_VEDANA)
    /** 4.2.92 शेषे: 4.3.25–4.3.133. */
    val shaishika = setOf(DerivationalMeaning.JATA, DerivationalMeaning.TATRA_BHAVA, DerivationalMeaning.VYAKHYANA,
        DerivationalMeaning.TATAH_AGATA, DerivationalMeaning.PRABHAVATI, DerivationalMeaning.GACCHATI, DerivationalMeaning.ABHINISHKRAMATI,
        DerivationalMeaning.ADHIKRTYA_KRTA, DerivationalMeaning.SO_ASYA_NIVASA, DerivationalMeaning.PROKTA, DerivationalMeaning.UPAJNATA,
        DerivationalMeaning.KRTA_GRANTHA, DerivationalMeaning.TASYEDAM)
    /** 4.1.83 प्राग्दीव्यतोऽण्. */
    val pragdivyatiya = raktadi + shaishika + DerivationalMeaning.VIKARA
    /** 4.4.1 प्राग्वहतेष्ठक्. */
    val pragvahatiya = setOf(DerivationalMeaning.DIVYATI, DerivationalMeaning.SAMSKRTA, DerivationalMeaning.TARATI, DerivationalMeaning.CARATI,
        DerivationalMeaning.SAMSRSHTA, DerivationalMeaning.UNCHATI, DerivationalMeaning.RAKSHATI, DerivationalMeaning.HANTI,
        DerivationalMeaning.DHARMAM_CARATI, DerivationalMeaning.PANYA, DerivationalMeaning.SHILPA, DerivationalMeaning.PRAHARANA,
        DerivationalMeaning.MATI, DerivationalMeaning.SHILA, DerivationalMeaning.NIYUKTA, DerivationalMeaning.NIRVRTTA)
    /** 4.4.75 प्राग्घिताद्यत्. */
    val pragghitiya = setOf(DerivationalMeaning.VAHATI, DerivationalMeaning.VIDHYATI, DerivationalMeaning.LABDHA,
        DerivationalMeaning.ANAPETA, DerivationalMeaning.PRIYA, DerivationalMeaning.TATRA_SADHU)
    /** 5.1.1 प्राक् क्रीताच्छः. */
    val prakkritiya = setOf(DerivationalMeaning.HITA, DerivationalMeaning.TADARTHA)
    /** 5.1.19 आर्हात्: ठक्, and ठञ् after गोपुच्छ, a number or a measure. */
    val arhiya = setOf(DerivationalMeaning.KRITA, DerivationalMeaning.VIDITA, DerivationalMeaning.ARHATI)
    /** 5.1.18 प्राग्वतेष्ठञ्. */
    val pragvatiya = arhiya + setOf(DerivationalMeaning.NIRVRTTA, DerivationalMeaning.ADHISHTADI, DerivationalMeaning.PRAYOJANA)
}

/** 1.1.73 वृद्धिर्यस्याचामादिस्तद् वृद्धम् and 1.1.74 त्यदादीनि च. */
internal fun DerivationTerm.isVrddhaStem(): Boolean =
    varnas.firstOrNull { it is Svara } in setOf(Svara.AA, Svara.AI, Svara.AU) || surface in tyadadi

private val tyadadi = setOf("त्यद्", "तद्", "यद्", "एतद्", "इदम्", "अदस्", "एक", "द्वि", "युष्मद्", "अस्मद्", "भवत्", "किम्")

internal fun DerivationTerm.isIn(vararg stems: String) = surface in stems
internal fun DerivationTerm.endsWith(member: String) = varnas.size > member.toVarnas().size && varnas.takeLast(member.toVarnas().size) == member.toVarnas()
internal fun DerivationTerm.inGana(index: Int) = dev.panini.ganapatha.GanaPatha.isEligibleMember(index, surface, lexicalUses)
internal fun DerivationTerm.svaraCount() = varnas.count { it is Svara }
internal fun DerivationState.says(environment: DerivationalEnvironment) = context.has(environment)
/** 1.1.23 बहुगणवतुडति संख्या, with the numerals themselves. */
internal fun DerivationTerm.isSankhya() = surface in setOf("बहु", "गण", "कति", "एक", "द्वि", "त्रि", "चतुर्", "पञ्चन्", "षष्", "सप्तन्", "अष्टन्", "नवन्", "दशन्",
    "एकादशन्", "द्वादशन्", "विंशति", "त्रिंशत्", "चत्वारिंशत्", "पञ्चाशत्", "षष्टि", "सप्तति", "अशीति", "नवति", "शत", "सहस्र")
