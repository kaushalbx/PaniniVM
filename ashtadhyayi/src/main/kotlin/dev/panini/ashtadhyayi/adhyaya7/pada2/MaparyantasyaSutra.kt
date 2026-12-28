package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.personalPronounIdentity
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

object MaparyantasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.91",
    text = "मपर्यन्तस्य",
    hindiExplanation = "आगामी आदेश मकारपर्यन्त अंश के स्थान पर होते हैं।",
    type = SutraType.ADHIKARA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720091,
    role = SutraRole.Adhikara(endKrama = 720098),
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = sutra !in context.activeAdhikaras &&
        context.terms.any { it.kind == TermKind.PRATIPADIKA && it.personalPronounIdentity() != null } && context.terms.any { it.sourceSupAffix != null } ||
        sutra !in context.activeAdhikaras && PratyayottarapadayoshCaSutra.matches(context)
    override fun apply(context: DerivationState) = DerivationChange(context.copy(activeAdhikaras = context.activeAdhikaras + sutra),
        "7.2.91 governs the exact personal-pronoun portion through m.")
}
