package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.PadaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** The aṅga before a surviving parasmaipada सिच्, and whether इट् stands between them. */
internal data class SicLocus(val dhatu: DerivationTerm, val withIt: Boolean)


internal fun sicLocus(context: DerivationState): SicLocus? {
    // The vṛddhi rules read the aṅga once 7.2.35 has decided इट्: 7.2.4 and 7.2.7 turn on it.
    if (ArdhadhatukasyedValadehSutra.matches(context)) return null
    if (YamaramanamatamSakCaSutra.matches(context) || dev.panini.ashtadhyayi.adhyaya2.pada4.LungiCaSutra.matches(context)) return null
    if (dev.panini.ashtadhyayi.adhyaya2.pada4.GatisthaghupabhubhyahSicahParasmaipadesuSutra.matches(context)) return null
    val sicIndex = context.terms.indexOfFirst { isLiveSic(it) }
    if (sicIndex <= 0) return null
    val ending = context.terms.last()
    val parasmaipada = ending.sourceTingAffix?.pada == PadaType.PARASMAIPADA ||
        (ending.sourceTingAffix == null && context.effectiveContext.rupa.pada == PadaType.PARASMAIPADA)
    if (!parasmaipada) return null
    val dhatu = context.terms.subList(0, sicIndex).lastOrNull { it.kind == TermKind.DHATU } ?: return null
    return SicLocus(dhatu, context.terms[sicIndex - 1].id == "it-agama")
}

/** The Dhātupāṭha form of the root, anubandhas included: a request may carry the bare root. */
internal fun rootUpadesha(dhatu: DerivationTerm): String =
    dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: dhatu.upadesha

private val vowels: Set<Varna> = Svara.entries.toSet()

/** 1.1.1 वृद्धिरादैच् with 1.1.51 उरण् रपरः: अ→आ, इ ई ए→ऐ, उ ऊ ओ→औ, ऋ ॠ→आर्. */
private fun vrddhiOf(vowel: Varna): List<Varna>? = when (vowel) {
    Svara.A -> listOf(Svara.AA)
    Svara.I, Svara.II, Svara.E -> listOf(Svara.AI)
    Svara.U, Svara.UU, Svara.O -> listOf(Svara.AU)
    Svara.R, Svara.RR -> listOf(Svara.AA, Vyanjana.RA)
    else -> null
}

private fun vrddhiChange(context: DerivationState, dhatu: DerivationTerm, index: Int, sutra: String, why: String) =
    DerivationChange(
        context.replaceTermVarna(dhatu.id, index, requireNotNull(vrddhiOf(dhatu.varnas[index])), sutra)
            .copy(stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
        why,
    )

private fun alreadyVrddhi(context: DerivationState, dhatu: DerivationTerm): Boolean =
    context.appliedSutras.any { it in setOf("7.2.1", "7.2.2", "7.2.3", "7.2.7") } &&
        context.terms.any { it.id == dhatu.id }

/** 7.2.1 सिचि वृद्धिः परस्मैपदेषु: the final इक् of the aṅga (1.1.3) takes vṛddhi before parasmaipada सिच्: अनैषीत्, अकार्षीत्. */
object SiciVrddhihParasmaipadesuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.1",
    text = "सिचि वृद्धिः परस्मैपदेषु",
    hindiExplanation = "परस्मैपद सिच् परे होने पर इगन्त अङ्ग को वृद्धि होती है।",
    type = SutraType.NITYA, chapter = 7, pada = 2, optional = false, kramaValue = 720001,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    private val ik: Set<Varna> = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR)

    override fun matches(context: DerivationState): Boolean {
        val locus = sicLocus(context) ?: return false
        if (alreadyVrddhi(context, locus.dhatu)) return false
        // 7.2.5: जागृ and श्वि take no vṛddhi before इट्-सिच् (अजागरीत्, अश्वयीत्).
        if (locus.withIt && rootUpadesha(locus.dhatu) in setOf("जागृ", "टुओँश्वि")) return false
        return locus.dhatu.varnas.lastOrNull() in ik
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(sicLocus(context)).dhatu
        return vrddhiChange(context, dhatu, dhatu.varnas.lastIndex, sutra,
            "7.2.1 gives vṛddhi to the final इक् of the aṅga before parasmaipada सिच्.")
    }
}

/** 7.2.2 अतो ल्रान्तस्य: the अ just before a final र् or ल् takes vṛddhi before parasmaipada सिच्: अज्वालीत्, अक्षारीत्. */
object AtoLrantasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.2", text = "अतो ल्रान्तस्य",
    hindiExplanation = "रेफान्त और लकारान्त अङ्ग के समीपवर्ती अकार को परस्मैपद सिच् परे वृद्धि होती है।",
    type = SutraType.NITYA, chapter = 7, pada = 2, optional = false, kramaValue = 720002,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val locus = sicLocus(context) ?: return false
        if (alreadyVrddhi(context, locus.dhatu)) return false
        if (locus.withIt && rootUpadesha(locus.dhatu) in setOf("जागृ", "टुओँश्वि")) return false // 7.2.5: अजागरीत्
        val v = locus.dhatu.varnas
        return v.size >= 2 && v.last() in setOf(Vyanjana.RA, Vyanjana.LA) && v[v.size - 2] == Svara.A
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(sicLocus(context)).dhatu
        return vrddhiChange(context, dhatu, dhatu.varnas.size - 2, sutra,
            "7.2.2 gives vṛddhi to the अ before the final र्/ल् of the aṅga before parasmaipada सिच्.")
    }
}

/**
 * 7.2.3 वदव्रजहलन्तस्याचः: the vowel of वद्, व्रज् and of a हल्-final aṅga takes vṛddhi before parasmaipada सिच्:
 * अवादीत्, अव्राजीत्, अपाक्षीत्, अभैत्सीत्. 7.2.4 नेटि withholds it from a हलन्त aṅga before इट्-सिच् (अदेवीत्),
 * but not from वद् and व्रज्, which are named.
 */
object VadavrajaHalantasyacahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.3", text = "वदव्रजहलन्तस्याचः",
    hindiExplanation = "वद्, व्रज् और हलन्त अङ्ग के अच् को परस्मैपद सिच् परे वृद्धि होती है।",
    type = SutraType.NITYA, chapter = 7, pada = 2, optional = false, kramaValue = 720003,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    private fun vowelIndex(context: DerivationState): Int? {
        val locus = sicLocus(context) ?: return null
        if (alreadyVrddhi(context, locus.dhatu)) return null
        val v = locus.dhatu.varnas
        if (v.lastOrNull() !is Vyanjana) return null
        val named = rootUpadesha(locus.dhatu) in setOf("वदँ", "व्रजँ")
        if (locus.withIt && !named) return null // 7.2.4 नेटि
        return v.indexOfLast { it in vowels }.takeIf { it >= 0 && vrddhiOf(v[it]) != null }
    }

    override fun matches(context: DerivationState) = 
        // 6.1.58 gives सृज् and दृश् their अम् first: अद्राक्षीत्.
        context.terms.none { it.kind == dev.panini.derivation.TermKind.DHATU &&
            dev.panini.ashtadhyayi.adhyaya6.pada1.SrjidrsorJhalyAmAkitiSutra.governs(it) } && vowelIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(sicLocus(context)).dhatu
        return vrddhiChange(context, dhatu, requireNotNull(vowelIndex(context)), sutra,
            "7.2.3 gives vṛddhi to the vowel of the हलन्त aṅga (or वद्/व्रज्) before parasmaipada सिच्.")
    }
}

/**
 * 7.2.7 अतो हलादेर्लघोः: optionally, the light अ of a हल्-initial aṅga takes vṛddhi before इट्-सिच् in parasmaipada:
 * अपाठीत् / अपठीत्. 7.2.5 ह्म्यन्तक्षणश्वसजागृणिश्व्येदिताम् excludes roots ending in ह् म् य्, क्षण्, श्वस्, जागृ,
 * श्वि and the एदित् roots (अग्रहीत्, अस्यमीत्, अकखीत्). An अ lost by 6.4.48 still counts by 1.1.57
 * अचः परस्मिन् पूर्वविधौ, so the preceding अ is not upadhā there: अवधीत्.
 */
object AtoHaladerLaghohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.7", text = "अतो हलादेर्लघोः",
    hindiExplanation = "हलादि अङ्ग के लघु अकार को इडादि परस्मैपद सिच् परे विकल्प से वृद्धि होती है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 2, optional = true, kramaValue = 720007,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    private val noVrddhiFinals: Set<Varna> = setOf(Vyanjana.HA, Vyanjana.MA, Vyanjana.YA)

    private fun vowelIndex(context: DerivationState): Int? {
        val locus = sicLocus(context) ?: return null
        if (!locus.withIt || alreadyVrddhi(context, locus.dhatu)) return null
        if (context.substitutions.any { it.targetId == locus.dhatu.id && it.sutra == "6.4.48" } ||
            "6.4.48" in context.appliedSutras) return null
        val upadesha = rootUpadesha(locus.dhatu)
        if (upadesha.endsWith("ेँ") || upadesha in setOf("क्षणुँ", "श्वसँ", "जागृ", "टुओँश्वि")) return null // 7.2.5
        val v = locus.dhatu.varnas
        if (v.size < 3 || v.first() !is Vyanjana || v.last() !is Vyanjana || v.last() in noVrddhiFinals) return null
        // Light: the अ is followed by a single consonant, the aṅga's last sound.
        return (v.size - 2).takeIf { v[it] == Svara.A }
    }

    override fun matches(context: DerivationState) = vowelIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(sicLocus(context)).dhatu
        return vrddhiChange(context, dhatu, requireNotNull(vowelIndex(context)), sutra,
            "7.2.7 optionally gives vṛddhi to the light अ of the हलादि aṅga before इट्-सिच्.")
    }
}
