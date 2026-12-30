package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.71 यसोऽनुपसर्गात्: यस्यति, यसति; but आयस्यति, प्रयस्यति (Kāśikā).
 */
object YasoAnupasargatSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.71",
    text = "यसोऽनुपसर्गात्",
    hindiExplanation = "उपसर्गरहित यस् से विकल्प से श्यन् होता है: यस्यति, यसति।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310071,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState) = context.effectiveContext.upasargas.isEmpty() && beforeEnding(context)

    internal fun beforeEnding(context: DerivationState) = !context.hasSanadyantaDhatu() && !context.hasArdhadhatukaTing() && !context.isBhavaKarman() &&
        context.terms.last().sourceTingAffix != null && context.terms.any { it.sourceDhatuId == "04.0107" } &&
        context.samjnas.none { it.samjna == Samjna.UPASARGA } && context.allEffectiveTerms.none { it.upadesha in setOf("श्यन्", "शप्") }

    override fun apply(context: DerivationState) = DerivationChange(withShap(context), "3.1.71 leaves the root its शप् as the other option.")

    internal fun withShap(context: DerivationState) = context.insertBeforeTingOrLingAugment(DerivationTerm("shap", "शप्", TermKind.PRATYAYA,
        upadesha = "शप्", createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA))

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.71 declined: श्यन् follows.", applied = false))
}
