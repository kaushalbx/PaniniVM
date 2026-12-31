package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.isShitKrt
import dev.panini.derivation.isAshirling
import dev.panini.core.Lakara
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.LetFormation
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

object KartariShapSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.68",
    text = "कर्तरि शप्",
    hindiExplanation = "कर्तरि सार्वधातुक के पहले शप् होता है।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310068,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    blocks = setOf("6.1.68", "6.1.77", "6.1.78", "6.1.87", "6.1.88", "6.1.97", "6.1.101"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.effectiveContext.rupa.lakara !in setOf(Lakara.LIT, Lakara.LUNG) &&
                !context.effectiveContext.isAshirling && // 3.4.116: no vikaraṇa before an ārdhadhātuka ending
                !(context.effectiveContext.rupa.lakara == Lakara.LET && context.effectiveContext.letFormation == LetFormation.SIP_AORIST) &&
                // यक् of 3.1.67 is there already: क्रिया, with श (3.3.100).
                !context.isBhavaKarman() && context.terms.none { it.createdBySutra == "3.1.67" } && context.terms.lastOrNull()?.takeIf { it.id != "taddhita" }?.let { last -> last.upadesha in
                    (TingAffix.entries.map { it.upadesha } + setOf("शतृँ", "शानच्")) || last.isShitKrt() ||
                    // 1.1.56: a तिङ् replaced by 3.4.84 (ब्रू's णल् etc.) is still a तिङ्.
                    (last.sourceTingAffix != null && context.appliedSutras.any { number -> number == "3.4.83" || number == "3.4.84" }) } == true &&
                context.allEffectiveTerms.none { it.kind == TermKind.PRATYAYA && it.id != "krt" && it.upadesha in setOf("शप्", "श्यन्", "श्नु", "श", "श्नम्", "श्ना", "उ", "स्य", "तासि") }

    override fun apply(context: DerivationState): DerivationChange {
        val shap = DerivationTerm(
            id = "shap",
            surface = "शप्",
            kind = TermKind.PRATYAYA,
            upadesha = "शप्",
            createdBySutra = number,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
        )
        return DerivationChange(
            state = context.insertBeforeTingOrLingAugment(shap),
            explanation = "3.1.68 introduces शप् after the dhātu.",
        )
    }
}
