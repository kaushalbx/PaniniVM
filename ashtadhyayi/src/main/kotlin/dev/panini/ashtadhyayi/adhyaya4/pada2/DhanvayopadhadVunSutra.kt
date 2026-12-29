package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.121 धन्वयोपधाद् वुञ्: साङ्काश्यक, काम्पिल्यक, पारेधन्वक. */
object DhanvayopadhadVunSutra : TaddhitaAffixSutra(
    "4.2.121", "धन्वयोपधाद् वुञ्",
    "सूत्र में कहे शब्दों से शैषिक अर्थ में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("धन्वन्") || stem.isIn("साङ्काश्य", "काम्पिल्य")
}
