package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.84 अवयसि ठंश्च: षण्मासिक, षाण्मास्य. */
object AvayasiThamshcaSutra : TaddhitaAffixSutra(
    "5.1.84", "अवयसि ठंश्च",
    "षण्मास से सूत्र के अर्थ में ठन् और ण्यत् होता है।",
    setOf(DerivationalMeaning.NIRVRTTA, DerivationalMeaning.ADHISHTADI), listOf("ठन्", "ण्यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("षण्मास")
}
