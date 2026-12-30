package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.27 विनञ्भ्यां नानाञौ न सह: विना, नाना. */
object VinanbhyamNananauSutra : TaddhitaAffixSutra(
    "5.2.27", "विनञ्भ्यां नानाञौ न सह",
    "वि, न से सूत्र के अर्थ में ना होता है।",
    setOf(DerivationalMeaning.ASAHA), listOf("ना"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वि", "न")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when (stem.surface) { "न" -> "नाञ्"; else -> "ना" })
}
