package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.64 बह्वच्पूर्वपदाट्ठच्: द्वादशान्यिक, त्रयोदशान्यिक. */
object BahvacpurvapadatthacSutra : TaddhitaAffixSutra(
    "4.4.64", "बह्वच्पूर्वपदाट्ठच्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ठच् होता है।",
    setOf(DerivationalMeaning.ADHYAYANE_VRTTA), listOf("ठच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("न्य") && stem.svaraCount() > 3
}
