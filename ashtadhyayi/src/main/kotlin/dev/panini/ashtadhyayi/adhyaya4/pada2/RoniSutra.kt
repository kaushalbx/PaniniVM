package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.78 रोणी: रौण, आजकरोण. */
object RoniSutra : TaddhitaAffixSutra(
    "4.2.78", "रोणी",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    TaddhitaArtha.caturartha, listOf("अण्"), blocks = setOf("4.2.73"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("रोणी") || stem.endsWith("रोणी") || stem.endsWith("रोण")
}
