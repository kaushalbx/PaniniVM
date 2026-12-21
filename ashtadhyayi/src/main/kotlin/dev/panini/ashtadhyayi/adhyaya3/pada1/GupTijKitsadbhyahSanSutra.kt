package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 3.1.5 गुप्तिज्किद्भ्यः सन्: गुप् (गोपने), तिज् (निशाने) and कित् (निवासे) take सन्, in the senses the Kāśikā gives — blaming,
 * forbearing and treating a disease (निन्दाक्षमाव्याधिप्रतीकारेषु): जुगुप्सते, तितिक्षते, चिकित्सति. Elsewhere they take their
 * usual affixes (गोपयति, तेजयति). The speaker states the sense. This सन् is not ārdhadhātuka (Kāśikā on 3.1.7: न पूर्वत्र),
 * so it takes no इट् and causes no guṇa.
 */
object GupTijKitsadbhyahSanSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.5", text = "गुप्तिज्किद्भ्यः सन्",
    hindiExplanation = "निन्दा अर्थ में गुप्, क्षमा अर्थ में तिज् और रोग के उपचार अर्थ में कित् धातु से सन् प्रत्यय होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = false, kramaValue = 310005,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    blocks = setOf("3.1.7", "3.1.25", "3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81"),
), DerivationSutra {
    /** The root and the sense in which it takes this सन्. */
    val senses = mapOf(
        "01.1125" to DerivationalEnvironment.NINDA,
        "01.1126" to DerivationalEnvironment.KSHAMA,
        "01.1148" to DerivationalEnvironment.VYADHIPRATIKARA,
    )

    override fun matches(context: DerivationState): Boolean = context.takesSvarthaSan(senses)

    /** Kāśikā on 3.1.7 (न पूर्वत्र): the सन् of 3.1.5–3.1.6 is not ārdhadhātuka, so it takes no इट् and causes no guṇa. */
    fun DerivationTerm.isNonArdhadhatukaSan(): Boolean = upadesha == "सन्" && createdBySutra in setOf("3.1.5", "3.1.6")

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        state = context.withSvarthaSan(number),
        explanation = "3.1.5 introduces सन् after ${context.terms.first { it.kind == TermKind.DHATU }.surface}.",
    )
}

/** सन् asked for, after one of the [senses] roots used in its stated sense. */
internal fun DerivationState.takesSvarthaSan(senses: Map<String, DerivationalEnvironment>): Boolean {
    if ("सन्" !in effectiveContext.requestedSanadi || allEffectiveTerms.any { it.upadesha == "सन्" }) return false
    val dhatu = terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
    val sense = senses[dhatu.sourceDhatuId] ?: return false
    return sense in effectiveContext.environments
}

internal fun DerivationState.withSvarthaSan(sutra: String): DerivationState {
    val san = DerivationTerm("san", "सन्", TermKind.PRATYAYA, upadesha = "सन्", createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
    val introduced = if (terms.lastOrNull()?.kind == TermKind.PRATYAYA) insertBeforeTingOrLingAugment(san) else addTerm(san)
    return introduced.copy(stage = stage)
}
