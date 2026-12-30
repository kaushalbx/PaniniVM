package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.60 पञ्चद्दशतौ वर्गे वा: पञ्चत्, पञ्चक, दशत्, दशक. */
object PancaddashatauVargeSutra : TaddhitaAffixSutra(
    "5.1.60", "पञ्चद्दशतौ वर्गे वा",
    "पञ्चन्, दशन् से सूत्र के अर्थ में डति विकल्प से होता है।",
    setOf(DerivationalMeaning.ASYA_PARIMANA), listOf("डतिँ"), vibhasha = true, blocks = setOf("5.1.22"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पञ्चन्", "दशन्") && state.says(DerivationalEnvironment.VARGA)
}
