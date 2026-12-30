package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.121 द्व्यचः: दात्तेय, गौपेय. */
object DvyacahSutra : TaddhitaAffixSutra(
    "4.1.121", "द्व्यचः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ढक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढक्"), blocks = setOf("4.1.113", "4.1.95", "4.1.112"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.svaraCount() == 2 && stem.sourceSuffixUpadeshas.any(striAffixes::contains)
}
