package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.118 पीलाया वा: पैल, पैलेय. */
object PilayaVaSutra : TaddhitaAffixSutra(
    "4.1.118", "पीलाया वा",
    "पीला से प्रकृत अर्थ में अण् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("अण्"), vibhasha = true, blocks = setOf("4.1.121", "4.1.120"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पीला")
}
