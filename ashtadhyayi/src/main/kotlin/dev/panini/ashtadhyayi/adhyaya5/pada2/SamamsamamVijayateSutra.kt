package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.12 समांसमां विजायते: समांसमीन. */
object SamamsamamVijayateSutra : TaddhitaAffixSutra(
    "5.2.12", "समांसमां विजायते",
    "समांसमा से सूत्र के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.VIJAYATE), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समांसमा")
}
