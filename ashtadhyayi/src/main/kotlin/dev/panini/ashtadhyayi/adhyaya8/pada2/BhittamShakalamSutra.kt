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
 * 8.2.59 भित्तं शकलम्: भिद् keeps the niṣṭhā त, भित्त, when a piece is meant; otherwise भिन्न.
 */
object BhittamShakalamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.59",
    text = "भित्तं शकलम्",
    hindiExplanation = "टुकड़े के अर्थ में भिद् से भित्त बनता है, निष्ठा का त न नहीं होता।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820059,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSiteRaw()
            ?.takeIf { "8.2.59" !in it.affix.establishedBySutras }
        ?.takeIf { site -> site.upadesha == "भिदिँर्" && DerivationalEnvironment.SHAKALA in context.context.environments }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        requireNotNull(site(context)).let { context.retainTermVarna(it.affix.id, 0, Vyanjana.TA, sutra) },
        "8.2.59: the niṣṭhā त stays.",
    )
}
