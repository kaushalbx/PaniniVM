package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.141 महाकुलादञ्खञौ: माहाकुल, माहाकुलीन, महाकुलीन. */
object MahakuladankhanauSutra : TaddhitaAffixSutra(
    "4.1.141", "महाकुलादञ्खञौ",
    "महाकुल से प्रकृत अर्थ में अञ् और खञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("अञ्", "खञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("महाकुल")
}
