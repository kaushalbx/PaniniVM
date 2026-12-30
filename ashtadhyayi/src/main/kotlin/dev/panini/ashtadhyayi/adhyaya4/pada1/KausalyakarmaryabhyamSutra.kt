package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.155 कौसल्यकार्मार्याभ्यां च: कौसल्यायनि, कार्मार्यायणि. */
object KausalyakarmaryabhyamSutra : TaddhitaAffixSutra(
    "4.1.155", "कौसल्यकार्मार्याभ्यां च",
    "कौसल्य, कार्मार्य से सूत्र के अर्थ में फिञ् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("फिञ्"), blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कौसल्य", "कार्मार्य")
}
