package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.isShitKrt
import dev.panini.core.Prayoga
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.ItProcessingPhase
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * Sūtra 3.1.67 सार्वधातुके यक्.
 * Prescribes yak vikaraṇa pratyaya in passive (karmaṇi) and bhāve before Sārvadhātuka affixes.
 */
object SarvadhatukeYakSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.67", text = "सार्वधातुके यक्",
    hindiExplanation = "भाव और कर्म में सार्वधातुक प्रत्यय परे रहते धातु से 'यक्' विकरण होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = false, kramaValue = 310067,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    // Like शप् (3.1.68), it comes between the root and the ending before their sounds can join.
    blocks = setOf("6.1.68", "6.1.77", "6.1.78", "6.1.87", "6.1.88", "6.1.97", "6.1.101"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        // 3.3.100 कृञः श च: the श says the act, so यक् stands before it: क्रिया.
        context.terms.lastOrNull()?.let { it.isShitKrt() && it.createdBySutra == "3.3.100" } == true && context.allEffectiveTerms.none { it.upadesha == "यक्" } ||
        context.effectiveContext.rupa.prayoga in setOf(Prayoga.KARMANI, Prayoga.BHAVE) &&
        !context.hasArdhadhatukaTing() &&
        (context.terms.lastOrNull()?.upadesha in TingAffix.entries.map { it.upadesha } || context.terms.lastOrNull()?.isShitKrt() == true) &&
        context.allEffectiveTerms.none { it.upadesha == "यक्" }

    override fun apply(context: DerivationState): DerivationChange {
        val yak = DerivationTerm(
            "yak", "यक्", TermKind.PRATYAYA, upadesha = "यक्",
            createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
        )
        return DerivationChange(
            state = context.insertBeforeTingOrLingAugment(yak),
            explanation = "3.1.67 prescribes यक् in karmaṇi/bhāve Sārvadhātuka.",
        )
    }
}
