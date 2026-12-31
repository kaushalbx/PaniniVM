package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.44 ल्वादिभ्यः: after the kryādi roots लूञ् … व्री (9.16–9.40): लून, जीन.
 *
 * Vārttikas: `DugvorDirghashCaVartika`, `PunoVinasheVartika`, `SinoterGrasakarmakartrkasyaVartika`.
 */
object LvadibhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.44", text = "ल्वादिभ्यः",
    hindiExplanation = "लूञ् आदि क्र्यादि धातुओं से परे निष्ठा के त को न होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820044,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()?.takeIf {
        it.id.startsWith("09.") && it.id.substringAfter('.').toInt() in 16..40 }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra), "8.2.44 replaces the niṣṭhā त with न after a ल्वादि root.")
}
