package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.155 ञितश्च तत्प्रत्ययात्: दैवदारव, कापोत, औष्ट्रक, ऐणेय. */
object NitashcaTatpratyayatSutra : TaddhitaAffixSutra(
    "4.3.155", "ञितश्च तत्प्रत्ययात्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("अञ्"), blocks = setOf("4.3.143", "4.3.144", "4.3.137"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("अञ्", "ट्लञ्", "वुञ्", "ढञ्", "यञ्") && state.says(DerivationalEnvironment.VIKARANTA)
}
