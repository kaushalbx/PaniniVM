package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.30 कमेर्णिङ्: कामयते, कामयेते, कामयन्ते. The ण् is for vṛddhi and the ङ् for the ātmanepada (Kāśikā).
 */
object KamerNingSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.30",
    text = "कमेर्णिङ्",
    hindiExplanation = "कम् से णिङ् प्रत्यय होता है: कामयते।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310030,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAyadi("01.0511")

    private fun bhava(context: DerivationState) = context.effectiveContext.rupa.lakara == null &&
        context.effectiveContext.requestedMeaning == DerivationalMeaning.BHAVA &&
        context.allEffectiveTerms.any { it.upadesha == "कम्" || it.surface == "कम्" } && context.allEffectiveTerms.none { it.upadesha == "णिङ्" }

    override val appliesByDefault = false

    override fun matches(context: DerivationState) = bhava(context) || root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val ning = DerivationTerm("ning", "णिङ्", TermKind.PRATYAYA, upadesha = "णिङ्", createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(if (bhava(context)) context.addTerm(ning) else context.insertBeforeTingOrLingAugment(ning), "3.1.30 gives कम् णिङ्.")
    }

    /** 3.1.31 आयादय आर्धधातुके वा: before an ārdhadhātuka the affix is optional; the form without it is given first. */
    override fun applyAll(state: DerivationState): List<DerivationChange> = if (state.ayadiBeforeSanPending())
        listOf(apply(state), DerivationChange(state.withoutAyadi("01.0511"), "3.1.31: the affix is left out before सन्."))
    else listOfNotNull(apply(state),
        DerivationChange(state, "3.1.31: the affix is optional before an ārdhadhātuka.", applied = false).takeIf { !bhava(state) && state.ayadiOptional() })
}
