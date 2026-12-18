package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.52 पचो वः: after पच् the niṣṭhā त becomes व: पक्वः. */
object PacoVahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.52",
    text = "पचो वः",
    hindiExplanation = "पच् से परे निष्ठा के त को व होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820052,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf { it.upadesha == "डुपचँष्" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceTermVarna(requireNotNull(site(context)).affix.id, 0, listOf(Vyanjana.VA), sutra),
        "8.2.52 replaces the niṣṭhā त with व.",
    )
}
