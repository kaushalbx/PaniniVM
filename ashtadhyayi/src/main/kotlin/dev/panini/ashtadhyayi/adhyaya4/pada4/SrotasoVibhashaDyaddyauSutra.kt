package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.113 स्रोतसो विभाषा ड्यड्ड्यौ: स्रोत्य, स्रोतस्य. */
object SrotasoVibhashaDyaddyauSutra : TaddhitaAffixSutra(
    "4.4.113", "स्रोतसो विभाषा ड्यड्ड्यौ",
    "स्रोतस् से सूत्र के अर्थ में ड्यत् और ड्य विकल्प से होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ड्यत्", "ड्य"), vibhasha = true, blocks = setOf("4.4.110"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("स्रोतस्") && state.says(DerivationalEnvironment.CHANDAS)
}
