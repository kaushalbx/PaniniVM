package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.2.107 ऊषसुषिमुष्कमधो रः: ऊषर, सुषिर, मुष्कर, मधुर; खर, मुखर, कुञ्जर by its vārttika.
 *
 * Vārttikas: `KacchvaHrasvatvamVartika`, `NagaPamsuPandubhyahVartika`.
 */
object UshasushimushkamadhoRahSutra : TaddhitaAffixSutra(
    "5.2.107", "ऊषसुषिमुष्कमधो रः",
    "ऊष, सुषि, मुष्क, मधु से मत्वर्थ में र होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("र"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ऊष", "सुषि", "मुष्क", "मधु", "ख", "मुख", "कुञ्ज")
}
