package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.10 द्वीपादनुसमुद्रं यञ्: द्वैप्य. */
object DvipadanusamudramSutra : TaddhitaAffixSutra(
    "4.3.10", "द्वीपादनुसमुद्रं यञ्",
    "द्वीप से शैषिक अर्थ में यञ् होता है।",
    TaddhitaArtha.shaishika, listOf("यञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्वीप")
}
