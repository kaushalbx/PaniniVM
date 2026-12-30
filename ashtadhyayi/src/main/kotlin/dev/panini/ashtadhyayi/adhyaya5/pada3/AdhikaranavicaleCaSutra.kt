package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.43 अधिकरणविचाले च: एकं राशिं पञ्चधा कुरु: one heap is made five, or many one. */
object AdhikaranavicaleCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.43", text = "अधिकरणविचाले च",
    hindiExplanation = "द्रव्य की संख्या बदलने में भी संख्या से धा होता है।",
    type = SutraType.UTSARGA, chapter = 5, pada = 3, optional = false, kramaValue = 530043,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.context.requestedMeaning == DerivationalMeaning.ADHIKARANA_VICALA &&
        context.terms.singleOrNull()?.let { it.kind == TermKind.PRATIPADIKA && dev.panini.sankhya.SankhyaResolver.isSankhya(it.upadesha) } == true

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.copy(terms = context.terms + DerivationTerm("taddhita_dha", "धा", TermKind.PRATYAYA, upadesha = "धा", createdBySutra = sutra)), "5.3.43 adds धा.")
}
