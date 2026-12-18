package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.53 क्षायो मः: after क्षै the niṣṭhā त becomes म: क्षामः. */
object KshayoMahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.53",
    text = "क्षायो मः",
    hindiExplanation = "क्षै से परे निष्ठा के त को म होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820053,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf { it.upadesha == "क्षै" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceTermVarna(requireNotNull(site(context)).affix.id, 0, listOf(Vyanjana.MA), sutra),
        "8.2.53 replaces the niṣṭhā त with म.",
    )
}
