package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.112 इञश्च: दाक्ष, प्लाक्ष, माहक. */
object InashcaP42Sutra : TaddhitaAffixSutra(
    "4.2.112", "इञश्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    TaddhitaArtha.shaishika, listOf("अण्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("इञ्")
}
