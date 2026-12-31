package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.isShitKrt
import dev.panini.core.Lakara
import dev.panini.core.DhatuGana
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 3.1.79: तनादिकृञ्भ्य उः. The उ vikaraṇa follows Tanādi roots and कृञ्. */
object TanadiKrnjbhyahUhSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.79",
    text = "तनादिकृञ्भ्य उः",
    hindiExplanation = "तनादि-गण के धातुओं और कृञ् से परे उ विकरण होता है।",
    type = SutraType.APAVADA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310079,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    blocks = setOf("3.1.68", "7.3.84"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
        return !context.hasSanadyantaDhatu() && !context.hasArdhadhatukaTing() && !context.isBhavaKarman() && context.terms.none { it.createdBySutra == "3.1.67" } && dhatu.gana == DhatuGana.TANADI &&
            (context.terms.lastOrNull()?.upadesha in TingAffix.entries.map { it.upadesha } || context.terms.lastOrNull()?.isShitKrt() == true) &&
            context.allEffectiveTerms.none { it.id == "tanadi-u" }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val u = DerivationTerm("tanadi-u", "उ", TermKind.PRATYAYA, upadesha = "उ")
        return DerivationChange(
            state = context.insertBeforeTingOrLingAugment(u),
            explanation = "3.1.79 introduces उ after a Tanādi root.",
        )
    }
}
