package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.138 गहादिभ्यश्च: गहीय. */
object GahadibhyashCaSutra : TaddhitaAffixSutra(
    "4.2.138", "गहादिभ्यश्च",
    "गहादि से शैषिक अर्थों में छ होता है।",
    TaddhitaArtha.shaishika, listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(111)
}
