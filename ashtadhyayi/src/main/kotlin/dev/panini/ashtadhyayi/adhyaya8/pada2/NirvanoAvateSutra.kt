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
 * 8.2.50 निर्वाणोऽवाते: निर् with वा gives निर्वाण, read with ण, unless the wind is meant: निर्वाणोऽग्निः; but निर्वातो वातः.
 */
object NirvanoAvateSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.50",
    text = "निर्वाणोऽवाते",
    hindiExplanation = "हवा के बुझाने का अर्थ न हो, तो निर् से परे वा धातु से निष्ठा का त न होकर निर्वाण बनता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820050,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()
        ?.takeIf { site -> site.id == "02.0045" && context.nisthaUpasarga()?.upadesha == "निर्" &&
            DerivationalEnvironment.VATA !in context.context.environments }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra),
        "8.2.50: the niṣṭhā त becomes न.",
    )
}
