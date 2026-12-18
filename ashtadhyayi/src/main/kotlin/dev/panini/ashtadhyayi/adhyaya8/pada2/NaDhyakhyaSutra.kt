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
 * 8.2.57 न ध्याख्यापॄमूर्छिमदाम्: after ध्यै, ख्या, पॄ, मुर्छ् and मद् the niṣṭhā त stays: ध्यात, ख्यात, पूर्त, मूर्त, मत्त.
 */
object NaDhyakhyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.57",
    text = "न ध्याख्यापॄमूर्छिमदाम्",
    hindiExplanation = "ध्यै, ख्या, पॄ, मूर्छ् और मद् धातुओं से परे निष्ठा के त को न नहीं होता, जैसे ध्यातः, ख्यातः, पूर्तः, मूर्तः, मत्तः।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820057,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSiteRaw()
            ?.takeIf { "8.2.57" !in it.affix.establishedBySutras }
        ?.takeIf { site -> site.isNaDhyadi() }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        requireNotNull(site(context)).let { context.retainTermVarna(it.affix.id, 0, Vyanjana.TA, sutra) },
        "8.2.57: the niṣṭhā त stays.",
    )
}
