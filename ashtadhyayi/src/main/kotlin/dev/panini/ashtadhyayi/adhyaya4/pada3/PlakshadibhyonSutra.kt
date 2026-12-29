package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.164 प्लक्षादिभ्योऽण्: प्लाक्ष, आश्वत्थ, ऐङ्गुद. */
object PlakshadibhyonSutra : TaddhitaAffixSutra(
    "4.3.164", "प्लक्षादिभ्योऽण्",
    "प्लक्ष, न्यग्रोध, अश्वत्थ, इङ्गुदी आदि से उसके फल के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.PHALA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("प्लक्ष", "न्यग्रोध", "अश्वत्थ", "इङ्गुदी", "शिग्रु", "कर्कन्तु", "बृहती")
}
