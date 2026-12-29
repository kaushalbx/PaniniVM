package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.111 काण्डाण्डादीरन्नीरचौ: काण्डीर, अण्डीर. */
object KandandadIrannirachauSutra : TaddhitaAffixSutra(
    "5.2.111", "काण्डाण्डादीरन्नीरचौ",
    "काण्ड से ईरन् और अण्ड से ईरच् मत्वर्थ में होते हैं।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("ईरन्"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("काण्ड", "अण्ड")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("काण्ड")) "ईरन्" else "ईरच्")
}
