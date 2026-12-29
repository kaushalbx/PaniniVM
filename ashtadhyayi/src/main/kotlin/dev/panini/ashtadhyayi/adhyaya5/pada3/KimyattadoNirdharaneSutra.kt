package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.92 किंयत्तदो निर्द्धारणे द्वयोरेकस्य डतरच्: कतर, यतर, ततर. */
object KimyattadoNirdharaneSutra : TaddhitaAffixSutra(
    "5.3.92", "किंयत्तदो निर्द्धारणे द्वयोरेकस्य डतरच्",
    "किम्, यद् और तद् से, दो में से एक को चुनने में, डतरच् होता है।",
    setOf(DerivationalMeaning.NIRDHARANA_DVAYOH), listOf("डतरच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("किम्", "यद्", "तद्")
}
