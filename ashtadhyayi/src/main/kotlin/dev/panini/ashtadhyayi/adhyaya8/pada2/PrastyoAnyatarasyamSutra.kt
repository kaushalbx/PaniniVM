package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.DerivationalMeaning
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.54 प्रस्त्योऽन्यतरस्याम्: after प्र + स्त्यै (स्ती by 6.1.23), the niṣṭhā त optionally becomes म: प्रस्तीम, प्रस्तीत.
 */
object PrastyoAnyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.54",
    text = "प्रस्त्योऽन्यतरस्याम्",
    hindiExplanation = "प्र से परे स्त्यै धातु से निष्ठा के त को विकल्प से म होता है — प्रस्तीमः या प्रस्तीतः।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = true,
    kramaValue = 820054,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()
        ?.takeIf { site -> site.id == "01.1059" && site.root.varnas.last() == Svara.II }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceTermVarna(requireNotNull(site(context)).affix.id, 0, listOf(Vyanjana.MA), sutra),
        "8.2.54: the niṣṭhā त becomes म.",
    )
}
