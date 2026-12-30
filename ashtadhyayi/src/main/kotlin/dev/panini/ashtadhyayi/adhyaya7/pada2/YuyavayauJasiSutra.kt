package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.PersonalPronounIdentity
import dev.panini.derivation.personalPronounIdentity
import dev.panini.derivation.replacePersonalPronounMaparyanta
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

object YuyavayauJasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.93",
    text = "यूयवयौ जसि",
    hindiExplanation = "जस् परे युष्मदस्मदोः मपर्यन्त अंश को यूय और वय आदेश होते हैं।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720093,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = "7.1.39" !in context.appliedSutras && nominativeTarget(context, SupAffix.JAS, sutra) != null
    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(nominativeTarget(context, SupAffix.JAS, sutra))
        val replacement = if (stem.personalPronounIdentity() == PersonalPronounIdentity.YUSMAD)
            listOf(Vyanjana.YA, Svara.UU, Vyanjana.YA, Svara.A) else listOf(Vyanjana.VA, Svara.A, Vyanjana.YA, Svara.A)
        return DerivationChange(context.replacePersonalPronounMaparyanta(stem.id, replacement, sutra)
            .copy(stage = DerivationStage.ANGAKARYA), "7.2.93 substitutes yūya/vaya only through m, preserving the remaining ad.")
    }
}
