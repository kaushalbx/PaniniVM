package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.42 रदाभ्यां निष्ठातो नः पूर्वस्य च दः: after र् or द् the niṣṭhā त becomes न, and so does that द्: शीर्ण, भिन्न. */
object RadabhyamNisthatoNahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.42", text = "रदाभ्यां निष्ठातो नः पूर्वस्य च दः",
    hindiExplanation = "र् और द् से परे निष्ठा के त को न होता है, और पूर्व द् को भी न् होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820042,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf {
        !it.isNudadi() && it.root.varnas.lastOrNull() in setOf<Varna>(Vyanjana.RA, Vyanjana.DA) }
    override fun matches(context: DerivationState) = "6.1.36" !in context.appliedSutras && (site(context) != null)
    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra), "8.2.42 replaces the niṣṭhā त after र्/द् with न.")
}
