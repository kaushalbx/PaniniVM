package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.100 रङ्कोरमनुष्येऽण् च: राङ्कव, राङ्कवायण. */
object RankoramanushyenSutra : TaddhitaAffixSutra(
    "4.2.100", "रङ्कोरमनुष्येऽण् च",
    "रङ्कु से शैषिक अर्थ में अण् और ष्फक् होता है।",
    TaddhitaArtha.shaishika, listOf("अण्", "ष्फक्"), blocks = setOf("4.2.133", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("रङ्कु")
}
