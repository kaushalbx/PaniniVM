package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.111 पाथोनदीभ्यां ड्यण्: पाथ्य, नाद्य. */
object PathonadibhyamDyanSutra : TaddhitaAffixSutra(
    "4.4.111", "पाथोनदीभ्यां ड्यण्",
    "पाथस्, नदी से सूत्र के अर्थ में ड्यण् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ड्यण्"), blocks = setOf("4.4.110", "4.2.114", "4.2.97"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पाथस्", "नदी") && state.says(DerivationalEnvironment.CHANDAS)
}
