package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.109 एकशालायाष्ठजन्यतरस्याम्: एकशालिक, ऐकशालिक. */
object EkashalayashThacSutra : TaddhitaAffixSutra(
    "5.3.109", "एकशालायाष्ठजन्यतरस्याम्",
    "एकशाला से उसके समान के अर्थ में ठच् विकल्प से, नहीं तो ठक्, होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("ठच्", "ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("एकशाला")
}
