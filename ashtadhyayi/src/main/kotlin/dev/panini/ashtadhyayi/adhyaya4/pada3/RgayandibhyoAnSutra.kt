package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalMeaning
import dev.panini.derivation.HasRequestedMeaning
import dev.panini.derivation.TermKind
import dev.panini.ganapatha.GanaPatha
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 4.3.73: अणृगयनादिभ्यः. */
object RgayandibhyoAnSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.3.73", text = "अणृगयनादिभ्यः",
    hindiExplanation = "भव या व्याख्यान के अर्थ में ऋगयनादि प्रातिपदिकों से अण् प्रत्यय होता है।",
    type = SutraType.APAVADA, chapter = 4, pada = 3, optional = false, kramaValue = 430073,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, blocks = setOf("4.3.66", "4.3.53"),
), DerivationSutra {
    override fun matches(context: DerivationState) =
        (HasRequestedMeaning(DerivationalMeaning.TATRA_BHAVA).matches(context) || HasRequestedMeaning(DerivationalMeaning.VYAKHYANA).matches(context)) &&
            context.terms.any { it.kind == TermKind.PRATIPADIKA && GanaPatha.isEligibleMember(116, it.surface, it.lexicalUses) } &&
            context.allEffectiveTerms.none { it.upadesha == "अण्" }
    override fun apply(context: DerivationState) = DerivationChange(context.addTerm(DerivationTerm("an-suffix", "अण्", TermKind.PRATYAYA, upadesha = "अण्", createdBySutra = number, itProcessingPhase = dev.panini.derivation.ItProcessingPhase.RAW_UPADESHA)), "4.3.73 introduces अण् after an eligible ऋगयनादि term.")
}
