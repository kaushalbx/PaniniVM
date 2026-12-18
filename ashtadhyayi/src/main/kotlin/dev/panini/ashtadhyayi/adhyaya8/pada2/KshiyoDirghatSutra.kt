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
 * 8.2.46 क्षियो दीर्घात्: after क्षि (क्षये) with its vowel lengthened (6.4.60), the niṣṭhā त becomes न: क्षीणः, क्षीणवान्.
 */
object KshiyoDirghatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.46",
    text = "क्षियो दीर्घात्",
    hindiExplanation = "दीर्घ हुए क्षि धातु से परे निष्ठा के त को न होता है, जैसे क्षीणः।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820046,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()
        ?.takeIf { site -> site.id == "01.0269" && site.root.varnas.last() == Svara.II }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra),
        "8.2.46: the niṣṭhā त becomes न.",
    )
}
