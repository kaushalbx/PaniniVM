package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.108 वतण्डाच्च: वातण्ड्य. */
object VatandaccaSutra : TaddhitaAffixSutra(
    "4.1.108", "वतण्डाच्च",
    "वतण्ड से सूत्र के अर्थ में यञ् होता है।",
    setOf(DerivationalMeaning.GOTRA), listOf("यञ्"), blocks = setOf("4.1.92", "4.1.95", "4.1.105", "4.1.112"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वतण्ड") && state.says(DerivationalEnvironment.GOTRA_VISHESHA)
}
