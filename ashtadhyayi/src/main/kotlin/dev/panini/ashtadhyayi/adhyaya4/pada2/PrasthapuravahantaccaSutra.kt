package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.122 प्रस्थपुरवहान्ताच्च: मालाप्रस्थक, नान्दीपुरक, पैलुवहक. */
object PrasthapuravahantaccaSutra : TaddhitaAffixSutra(
    "4.2.122", "प्रस्थपुरवहान्ताच्च",
    "सूत्र में कहे शब्दों से शैषिक अर्थ में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isVrddhaStem() && listOf("प्रस्थ", "पुर", "वह").any(stem::endsWith)
}
