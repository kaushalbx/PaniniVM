package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.76 तनूकरणे तक्षः: तक्ष्णोति काष्ठम्, तक्षति काष्ठम्; but संतक्षति वाग्भिः (Kāśikā). That the root means paring wood, the speaker states.
 */
object TanukaraneTakshahSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.76",
    text = "तनूकरणे तक्षः",
    hindiExplanation = "छीलने के अर्थ में तक्ष् से विकल्प से श्नु होता है: तक्ष्णोति, तक्षति।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310076,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState): DerivationTerm? {
        if (context.hasSanadyantaDhatu() || context.hasArdhadhatukaTing() || context.isBhavaKarman() || DerivationalEnvironment.TANUKARANA !in context.effectiveContext.environments) return null
        if (context.terms.last().sourceTingAffix == null || context.allEffectiveTerms.any { it.upadesha == "श्नु" || it.upadesha == "शप्" }) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("01.0743") }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.insertBeforeTingOrLingAugment(DerivationTerm("shnu", "श्नु", TermKind.PRATYAYA,
        upadesha = "श्नु", createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "3.1.76 gives श्नु as the other option.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.76 declined: शप् stays.", applied = false))
}
