package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.127 धूमादिभ्यश्च: धौमक, वैदेहक. */
object DhumadibhyashcaSutra : TaddhitaAffixSutra(
    "4.2.127", "धूमादिभ्यश्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.2.125", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(109)
}
