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
 * 8.2.47 श्योऽस्पर्शे: after श्यै (शी by 6.1.24), the niṣṭhā त becomes न unless touch is meant: शीनं घृतम्; but शीतं जलम्.
 */
object ShyoAsparsheSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.47",
    text = "श्योऽस्पर्शे",
    hindiExplanation = "स्पर्श का अर्थ न हो, तो सम्प्रसारण हुए श्यै धातु से परे निष्ठा के त को न होता है, जैसे शीनं घृतम्।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820047,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()
        ?.takeIf { site -> site.id == "01.1118" && site.root.varnas.last() == Svara.II &&
            DerivationalEnvironment.SPARSHA !in context.context.environments }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra),
        "8.2.47: the niṣṭhā त becomes न.",
    )
}
