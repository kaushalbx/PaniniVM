package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.92 सम्परिपूर्वात् ख च: संवत्सरीण, संवत्सरीय, परिवत्सरीण, परिवत्सरीय. */
object SamparipurvatKhaSutra : TaddhitaAffixSutra(
    "5.1.92", "सम्परिपूर्वात् ख च",
    "संवत्सर, परिवत्सर से सूत्र के अर्थ में ख और छ होता है।",
    setOf(DerivationalMeaning.NIRVRTTA, DerivationalMeaning.ADHISHTADI), listOf("ख", "छ"), blocks = setOf("5.1.91"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("संवत्सर", "परिवत्सर") && state.says(DerivationalEnvironment.CHANDAS)
}
