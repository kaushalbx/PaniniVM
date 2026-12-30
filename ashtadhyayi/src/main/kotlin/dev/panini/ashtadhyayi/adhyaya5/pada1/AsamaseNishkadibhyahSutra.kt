package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.20 असमासे निष्कादिभ्यः: नैष्किक, पाणिक, पादिक, माषिक. */
object AsamaseNishkadibhyahSutra : TaddhitaAffixSutra(
    "5.1.20", "असमासे निष्कादिभ्यः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ठक् होता है।",
    TaddhitaArtha.arhiya, listOf("ठक्"), blocks = setOf("5.1.22"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(148)
}
