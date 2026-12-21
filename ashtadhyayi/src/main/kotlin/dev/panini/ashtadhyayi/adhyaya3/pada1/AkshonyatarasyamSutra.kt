package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.75 अक्षोऽन्यतरस्याम्: अक्ष्णोति, अक्षति (Kāśikā).
 */
object AkshonyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.75",
    text = "अक्षोऽन्यतरस्याम्",
    hindiExplanation = "अक्ष् से विकल्प से श्नु होता है: अक्ष्णोति, अक्षति।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310075,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState): DerivationTerm? {
        if (context.hasSanadyantaDhatu() || context.hasArdhadhatukaTing() || context.isBhavaKarman()) return null
        if (context.terms.last().sourceTingAffix == null || context.allEffectiveTerms.any { it.upadesha == "श्नु" || it.upadesha == "शप्" }) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("01.0742") }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.insertBeforeTingOrLingAugment(DerivationTerm("shnu", "श्नु", TermKind.PRATYAYA,
        upadesha = "श्नु", createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "3.1.75 gives श्नु as the other option.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.75 declined: शप् stays.", applied = false))
}
