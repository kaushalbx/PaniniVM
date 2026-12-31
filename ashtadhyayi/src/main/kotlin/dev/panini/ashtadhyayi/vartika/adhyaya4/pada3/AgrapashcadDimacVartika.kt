package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.23: अग्रिम, पश्चिम. */
object AgrapashcadDimacVartika : TaddhitaAffixSutra(
    "vartika:4.3.23:agra-pashcad-dimac", "अग्रपश्चाड्डिमच्",
    "अग्र और पश्चात् से शैषिक अर्थ में डिमच् होता है।",
    TaddhitaArtha.shaishika, listOf("डिमच्"), vibhasha = true, blocks = setOf("4.2.98", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अग्र", "पश्चात्")
}
