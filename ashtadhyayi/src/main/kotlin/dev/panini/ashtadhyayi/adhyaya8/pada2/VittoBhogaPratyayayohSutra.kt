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
 * 8.2.58 वित्तो भोगप्रत्यययोः: विद् (लाभे) keeps the niṣṭhā त, वित्त, when wealth or the renowned is meant; otherwise विन्न.
 */
object VittoBhogaPratyayayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.58",
    text = "वित्तो भोगप्रत्यययोः",
    hindiExplanation = "भोगने योग्य धन या प्रसिद्ध के अर्थ में विद् (लाभे) से वित्त बनता है, निष्ठा का त न नहीं होता।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820058,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSiteRaw()
            ?.takeIf { "8.2.58" !in it.affix.establishedBySutras }
        ?.takeIf { site -> site.id == "06.0168" && DerivationalEnvironment.BHOGA_PRATYAYA in context.context.environments }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        requireNotNull(site(context)).let { context.retainTermVarna(it.affix.id, 0, Vyanjana.TA, sutra) },
        "8.2.58: the niṣṭhā त stays.",
    )
}
