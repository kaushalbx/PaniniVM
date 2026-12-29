package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.140 अपूर्वपदादन्यतरस्यां यड्ढकञौ: कुल्य, कौलेयक, and कुलीन by 4.1.139. */
object ApurvapadadYaddhakanauSutra : TaddhitaAffixSutra(
    "4.1.140", "अपूर्वपदादन्यतरस्यां यड्ढकञौ",
    "पूर्वपद-रहित कुल से यत् और ढकञ् विकल्प से होते हैं।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("यत्", "ढकञ्"), vibhasha = true, blocks = setOf("4.1.139", "4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुल")
}
