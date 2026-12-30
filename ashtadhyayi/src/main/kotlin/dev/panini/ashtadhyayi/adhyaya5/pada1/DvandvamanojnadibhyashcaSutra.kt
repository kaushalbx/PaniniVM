package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.133 द्वन्द्वमनोज्ञादिभ्यश्च: मानोज्ञक, मनोज्ञत्व, काल्याणक, कल्याणत्व, गौपालपशुपालक, गोपालपशुपालत्व. */
object DvandvamanojnadibhyashcaSutra : TaddhitaAffixSutra(
    "5.1.133", "द्वन्द्वमनोज्ञादिभ्यश्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में वुञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("वुञ्"), vibhasha = true, blocks = setOf("5.1.124", "5.1.131"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.DVANDVA) || stem.inGana(169)
}
