package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.76 तद्वहति रथयुगप्रासङ्गम्: रथ्य, युग्य, प्रासङ्ग्य. */
object TadVahatiRathayugaSutra : TaddhitaAffixSutra(
    "4.4.76", "तद्वहति रथयुगप्रासङ्गम्",
    "रथ, युग, प्रासङ्ग से उसे वहता है अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.VAHATI), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("रथ", "युग", "प्रासङ्ग") || stem.endsWith("रथ")
}
