package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.142 दुष्कुलाड्ढक्: दौष्कुलेय, दुष्कुलीन. */
object DushkuladdhakSutra : TaddhitaAffixSutra(
    "4.1.142", "दुष्कुलाड्ढक्",
    "दुष्कुल से प्रकृत अर्थ में ढक् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढक्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दुष्कुल")
}
