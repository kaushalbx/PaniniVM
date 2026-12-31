package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.1.10 सर्वपुरुषाभ्यां णढञौ: सार्व, पौरुषेय; सर्वीय too, for the ण is optional (vārttika).
 * Vārttika: `PurushadVadhavikaraVartika`.
 */
object SarvapurushabhyamNadhanauSutra : TaddhitaAffixSutra(
    "5.1.10", "सर्वपुरुषाभ्यां णढञौ",
    "सर्व से ण और पुरुष से ढञ् हित अर्थ में होते हैं।",
    setOf(DerivationalMeaning.HITA), listOf("ण", "छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सर्व", "पुरुष")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = if (stem.isIn("सर्व")) listOf("ण", "छ") else listOf("ढञ्")
}
