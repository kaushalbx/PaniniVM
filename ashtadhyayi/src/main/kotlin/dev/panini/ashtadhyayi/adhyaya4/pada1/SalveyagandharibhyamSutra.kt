package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.169 साल्वेयगान्धारिभ्यां च: साल्वेय, गान्धार. */
object SalveyagandharibhyamSutra : TaddhitaAffixSutra(
    "4.1.169", "साल्वेयगान्धारिभ्यां च",
    "साल्वेय, गान्धारि से सूत्र के अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("अञ्"), blocks = setOf("4.1.171", "4.1.95", "4.1.122"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("साल्वेय", "गान्धारि")
}
