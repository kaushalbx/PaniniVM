package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.104 पथ्यतिथिवसतिस्वपतेर्ढञ्: पाथेय, आतिथेय, वासतेय, स्वापतेय. */
object PathyatithivasatisvapaterDhanySutra : TaddhitaAffixSutra(
    "4.4.104", "पथ्यतिथिवसतिस्वपतेर्ढञ्",
    "पथिन्, अतिथि, वसति, स्वपति से तत्र साधु अर्थ में ढञ् होता है।",
    setOf(DerivationalMeaning.TATRA_SADHU), listOf("ढञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पथिन्", "अतिथि", "वसति", "स्वपति")
}
