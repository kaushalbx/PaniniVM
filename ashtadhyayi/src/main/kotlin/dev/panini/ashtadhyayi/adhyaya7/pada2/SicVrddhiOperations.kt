package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.matchesAffix
import dev.panini.ashtadhyayi.adhyaya2.pada4.GatisthaghupabhubhyahSicahParasmaipadesuSutra
import dev.panini.ashtadhyayi.adhyaya2.pada4.LungiCaSutra
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana

/** The aṅga before a surviving parasmaipada सिच्, and whether इट् stands between them. */
internal data class SicLocus(val dhatu: DerivationTerm, val withIt: Boolean)

internal fun sicLocus(context: DerivationState): SicLocus? = context.once("sicLocus", ::findSicLocus)

private fun findSicLocus(context: DerivationState): SicLocus? {
    // The vṛddhi rules read the aṅga once 7.2.35 has decided इट्: 7.2.4 and 7.2.7 turn on it.
    if (ArdhadhatukasyedValadehSutra.matches(context) || context.optionalItPending() || StusudhunbhyahParasmaipadesuSutra.matches(context) || AnjehSiciSutra.matches(context)) return null
    if (YamaramanamatamSakCaSutra.matches(context) || LungiCaSutra.matches(context)) return null
    if (GatisthaghupabhubhyahSicahParasmaipadesuSutra.matches(context)) return null
    val sicIndex = context.terms.indexOfFirst { isLiveSic(it) }
    if (sicIndex <= 0) return null
    val ending = context.terms.last()
    val parasmaipada = ending.sourceTingAffix?.pada == PadaType.PARASMAIPADA ||
        (ending.sourceTingAffix == null && context.effectiveContext.rupa.pada == PadaType.PARASMAIPADA)
    if (!parasmaipada) return null
    val dhatu = context.terms.subList(0, sicIndex).lastOrNull { it.kind == TermKind.DHATU } ?: return null
    // 1.2.1: सिच् after कुटादि is ṅit, so 1.1.5 bars vṛddhi: अनुवीत्, अकडीत्.
    if (dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.governs(dhatu) && context.terms.none { it.matchesAffix(dev.panini.core.SanadiAffix.NIC) }) return null
    // A stem in आय is not the bare root: अगोपायीत्.
    if (context.hasSvarthaStem()) return null
    // Nor is a सन् or यङ् stem, whose अ 6.4.48 drops: अबुभूषीत्, not *अबुभौषीत्.
    if (context.terms.subList(context.terms.indexOf(dhatu) + 1, sicIndex).any { it.kind == TermKind.PRATYAYA && it.varnas.isNotEmpty() }) return null
    return SicLocus(dhatu, context.terms[sicIndex - 1].id == "it-agama")
}

/** The Dhātupāṭha form of the root, anubandhas included: a request may carry the bare root. */
internal fun rootUpadesha(dhatu: DerivationTerm): String =
    dhatu.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: dhatu.upadesha

/** 1.1.1 वृद्धिरादैच् with 1.1.51 उरण् रपरः: अ→आ, इ ई ए→ऐ, उ ऊ ओ→औ, ऋ ॠ→आर्. */
internal fun vrddhiOf(vowel: Varna): List<Varna>? = when (vowel) {
    Svara.A -> listOf(Svara.AA)
    Svara.I, Svara.II, Svara.E -> listOf(Svara.AI)
    Svara.U, Svara.UU, Svara.O -> listOf(Svara.AU)
    Svara.R, Svara.RR -> listOf(Svara.AA, Vyanjana.RA)
    else -> null
}

internal fun vrddhiChange(context: DerivationState, dhatu: DerivationTerm, index: Int, sutra: String, why: String) =
    DerivationChange(
        context.replaceTermVarna(dhatu.id, index, requireNotNull(vrddhiOf(dhatu.varnas[index])), sutra)
            .copy(stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
        why,
    )

internal fun alreadyVrddhi(context: DerivationState, dhatu: DerivationTerm): Boolean =
    context.appliedSutras.any { it in setOf("7.2.1", "7.2.2", "7.2.3", "7.2.7") } &&
        context.terms.any { it.id == dhatu.id }
