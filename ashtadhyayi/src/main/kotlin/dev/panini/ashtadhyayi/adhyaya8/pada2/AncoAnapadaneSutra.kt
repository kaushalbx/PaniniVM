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
 * 8.2.48 अञ्चोऽनपादाने: after अञ्च् (गतिपूजनयोः), the niṣṭhā त becomes न unless the apādāna is meant: समक्नौ पक्षिणः; उदक्तम् उदकं कूपात्.
 */
object AncoAnapadaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.48",
    text = "अञ्चोऽनपादाने",
    hindiExplanation = "अपादान के अर्थ को छोड़कर, अञ्च् धातु से परे निष्ठा के त को न होता है, जैसे समक्नौ।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820048,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()
        ?.takeIf { site -> site.id == "01.0215" && context.context.requestedMeaning != DerivationalMeaning.APADANA }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra),
        "8.2.48: the niṣṭhā त becomes न.",
    )
}
