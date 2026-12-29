package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.89 शिखाया वलच्: शिखावल. */
object ShikhayaValacSutra : TaddhitaAffixSutra(
    "4.2.89", "शिखाया वलच्",
    "शिखा से चातुरर्थिक अर्थ में वलच् होता है।",
    TaddhitaArtha.caturartha, listOf("वलच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शिखा")
}
