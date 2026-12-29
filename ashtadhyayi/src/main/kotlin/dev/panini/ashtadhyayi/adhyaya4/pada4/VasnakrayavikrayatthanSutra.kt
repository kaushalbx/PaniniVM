package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.13 वस्नक्रयविक्रयाट्ठन्: वस्निक, क्रयिक, विक्रयिक, क्रयविक्रयिक. */
object VasnakrayavikrayatthanSutra : TaddhitaAffixSutra(
    "4.4.13", "वस्नक्रयविक्रयाट्ठन्",
    "वस्न, क्रय, विक्रय, क्रयविक्रय से प्रकृत अर्थ में ठन् होता है।",
    setOf(DerivationalMeaning.JIVATI), listOf("ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वस्न", "क्रय", "विक्रय", "क्रयविक्रय")
}
