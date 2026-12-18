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
 * 8.2.49 दिवोऽविजिगीषायाम्: after दिव्, the niṣṭhā त becomes न unless the wish to win is meant: आद्यूनः; but द्यूतं वर्तते.
 */
object DivoAvijigishayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.49",
    text = "दिवोऽविजिगीषायाम्",
    hindiExplanation = "जीतने की इच्छा (जुआ) का अर्थ न हो, तो दिव् धातु से परे निष्ठा के त को न होता है, जैसे द्यूनः।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820049,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()
        ?.takeIf { site -> site.id == "04.0001" && DerivationalEnvironment.VIJIGISHA !in context.context.environments }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra),
        "8.2.49: the niṣṭhā त becomes न.",
    )
}
