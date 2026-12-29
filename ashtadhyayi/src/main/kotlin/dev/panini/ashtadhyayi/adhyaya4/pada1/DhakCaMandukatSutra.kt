package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.119 ढक् च मण्डूकात्: माण्डूकेय, माण्डूक, माण्डूकि. */
object DhakCaMandukatSutra : TaddhitaAffixSutra(
    "4.1.119", "ढक् च मण्डूकात्",
    "मण्डूक से प्रकृत अर्थ में ढक् और अण् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढक्", "अण्"), vibhasha = true, blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मण्डूक")
}
