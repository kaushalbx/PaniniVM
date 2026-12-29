package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.135 चतुष्पाद्भ्यो ढञ्: कामण्डलेय, जाम्बेय. */
object CatushpadbhyoDhanSutra : TaddhitaAffixSutra(
    "4.1.135", "चतुष्पाद्भ्यो ढञ्",
    "कमण्डलू, जम्बू, सुरभि से प्रकृत अर्थ में ढञ् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढञ्"), blocks = setOf("4.1.120"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कमण्डलू", "जम्बू", "सुरभि")
}
