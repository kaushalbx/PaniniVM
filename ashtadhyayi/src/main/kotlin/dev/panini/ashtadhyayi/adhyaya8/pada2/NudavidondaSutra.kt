package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.56 नुदविदोन्दत्राघ्राह्रीभ्योऽन्यतरस्याम्: नुन्न/नुत्त, समुन्न/समुत्त, त्राण/त्रात, घ्राण/घ्रात, ह्रीण/ह्रीत. */
object NudavidondaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.56", text = "नुदविदोन्दत्राघ्राह्रीभ्योऽन्यतरस्याम्",
    hindiExplanation = "नुद्, विद्, उन्द्, त्रा, घ्रा, ह्री से परे निष्ठा के त को विकल्प से न होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 2, optional = false, kramaValue = 820056,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override val hasAlternatives = true
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf { it.isNudadi() }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val site = requireNotNull(site(state))
        return listOf(
            DerivationChange(state.nisthaNatva(site, sutra), "8.2.56 replaces the niṣṭhā त with न (one option)."),
            DerivationChange(state.retainTermVarna(site.affix.id, 0, Vyanjana.TA, sutra), "8.2.56 is optional: the niṣṭhā त stays."),
        )
    }
}
