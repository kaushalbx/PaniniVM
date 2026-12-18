package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.51 शुषः कः: after शुष् the niṣṭhā त becomes क: शुष्कः. */
object ShushahKahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.51",
    text = "शुषः कः",
    hindiExplanation = "शुष् से परे निष्ठा के त को क होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820051,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf { it.upadesha == "शुषँ" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceTermVarna(requireNotNull(site(context)).affix.id, 0, listOf(Vyanjana.KA), sutra),
        "8.2.51 replaces the niṣṭhā त with क.",
    )
}
