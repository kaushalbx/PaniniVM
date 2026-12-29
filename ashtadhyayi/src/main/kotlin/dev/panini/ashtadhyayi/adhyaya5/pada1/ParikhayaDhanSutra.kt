package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.17 परिखाया ढञ्: पारिखेय. */
object ParikhayaDhanSutra : TaddhitaAffixSutra(
    "5.1.17", "परिखाया ढञ्",
    "परिखा से प्रकृत अर्थ में ढञ् होता है।",
    setOf(DerivationalMeaning.TADARTHA), listOf("ढञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परिखा")
}
