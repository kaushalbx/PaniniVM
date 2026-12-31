package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.51 अश्वक्षीरवृषलवणानामात्मप्रीतौ क्यचि: अश्वस्यति वडवा, क्षीरस्यति माणवकः, वृषस्यति गौः, लवणस्यत्युष्ट्रः; elsewhere अश्वीयति.
 *
 * Vārttikas: `KshiralavanayorLalasayamVartika`, `SarvapratipadikebhyoLalasayamVartika`.
 */
object AshvakshiravrshaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.51", text = "अश्वक्षीरवृषलवणानामात्मप्रीतौ क्यचि",
    hindiExplanation = "अपनी चाह के अर्थ में क्यच् परे अश्व, क्षीर, वृष, लवण को असुक् होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 1, optional = false, kramaValue = 710051,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.33"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (stem, affix) -> affix.upadesha == "क्यच्" && !affix.itProcessingPending && stem.upadesha in setOf("अश्व", "क्षीर", "वृष", "लवण") && stem.varnas.last() == Svara.A }?.first

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.ATMAPRITI) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.A, Vyanjana.SA), sutra) }, "7.1.51 adds असुक् before क्यच्.")
}
