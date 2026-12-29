package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.39 पदोत्तरपदं गृह्णाति: पौर्वपदिक, औत्तरपदिक. */
object PadottarapadamGrhnatiSutra : TaddhitaAffixSutra(
    "4.4.39", "पदोत्तरपदं गृह्णाति",
    "सूत्र में कहे शब्दों से उसे ग्रहण करने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.GRHNATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("पद")
}
