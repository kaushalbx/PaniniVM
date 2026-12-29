package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.93 वा बहूनां जातिपरिप्रश्ने डतमच्: कतम, यतम, ततम. */
object VaBahunamDatamacSutra : TaddhitaAffixSutra(
    "5.3.93", "वा बहूनां जातिपरिप्रश्ने डतमच्",
    "किम्, यद् और तद् से, बहुतों में से एक को चुनने में, डतमच् होता है।",
    setOf(DerivationalMeaning.NIRDHARANA_BAHUNAM), listOf("डतमच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("किम्", "यद्", "तद्")
}
