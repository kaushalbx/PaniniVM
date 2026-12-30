package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.62 गोषदादिभ्यो वुन्: गोषदक, मातरिश्वक. */
object GoshadadibhyoVunSutra : TaddhitaAffixSutra(
    "5.2.62", "गोषदादिभ्यो वुन्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में वुन् होता है।",
    setOf(DerivationalMeaning.ADHYAYA_ANUVAKA), listOf("वुन्"), blocks = setOf("5.2.59", "5.2.60"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(174)
}
