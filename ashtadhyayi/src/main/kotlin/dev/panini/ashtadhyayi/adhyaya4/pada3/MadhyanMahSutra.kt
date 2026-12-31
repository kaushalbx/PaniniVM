package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.3.8 मध्यान्मः: मध्यम; आदिम by its vārttika.
 *
 * Vārttika: `AvodhasorLopahVartika`.
 */
object MadhyanMahSutra : TaddhitaAffixSutra(
    "4.3.8", "मध्यान्मः",
    "मध्य से शैषिक अर्थों में म होता है।",
    TaddhitaArtha.shaishika, listOf("म"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मध्य", "आदि")
}
