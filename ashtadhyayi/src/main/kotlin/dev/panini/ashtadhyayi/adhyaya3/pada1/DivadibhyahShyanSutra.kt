package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.isShitKrt
import dev.panini.derivation.isAshirling
import dev.panini.core.Lakara
import dev.panini.core.DhatuGana
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 3.1.69: दिवादिभ्यः श्यन्. The श्यन् vikaraṇa follows Divādi roots. */
object DivadibhyahShyanSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.69",
    text = "दिवादिभ्यः श्यन्",
    hindiExplanation = "दिवादि-गण के धातुओं से परे श्यन् विकरण होता है।",
    type = SutraType.APAVADA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310069,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    blocks = setOf("3.1.68"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
        return "3.1.70" !in context.appliedSutras && "3.1.71" !in context.appliedSutras && "3.1.72" !in context.appliedSutras && !context.hasSanadyantaDhatu() && !context.hasArdhadhatukaTing() && !context.isBhavaKarman() && dhatu.gana == DhatuGana.DIVADI &&
            (context.terms.lastOrNull()?.upadesha in TingAffix.entries.map { it.upadesha } || context.terms.lastOrNull()?.isShitKrt() == true) &&
            context.allEffectiveTerms.none { it.upadesha == "श्यन्" }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val shyan = DerivationTerm(
            id = "shyan",
            surface = "श्यन्",
            kind = TermKind.PRATYAYA,
            upadesha = "श्यन्",
            createdBySutra = number,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
        )
        return DerivationChange(
            state = context.insertBeforeTingOrLingAugment(shyan),
            explanation = "3.1.69 introduces श्यन् after a Divādi root.",
        )
    }
}

/**
 * 3.4.113–114: a vikaraṇa of 3.1.68 ff. stands only before a sārvadhātuka tiṅ. In लिट्, लुट्, लृट्, लृङ् and
 * लुङ् the root meets an ārdhadhātuka affix first (लिट् by 3.4.115, तास्, स्य, च्लि), so no शप् or its apavāda arises.
 */
internal val ardhadhatukaLakaras = setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG, Lakara.LUNG)

/** 3.1.68 कर्तरि carries through 3.1.81: in कर्मणि and भावे यक् (3.1.67) takes the place of शप् and its apavādas. */
internal fun dev.panini.derivation.DerivationState.isBhavaKarman(): Boolean =
    effectiveContext.rupa.prayoga in setOf(dev.panini.core.Prayoga.KARMANI, dev.panini.core.Prayoga.BHAVE)

/** The tiṅ is ārdhadhātuka (3.4.115–116), so no sārvadhātuka vikaraṇa (3.1.67–3.1.81) follows the root. */
internal fun dev.panini.derivation.DerivationState.hasArdhadhatukaTing(): Boolean =
    effectiveContext.rupa.lakara in ardhadhatukaLakaras || effectiveContext.isAshirling
