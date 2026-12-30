package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.35 एनबन्यतरस्यामदूरेऽपञ्चम्याः: उत्तरेण, उत्तरात्, उत्तरतः, अधरेण, अधरात्, अधस्तात्. */
object EnabanyatarasyamadurepancamyahSutra : TaddhitaAffixSutra(
    "5.3.35", "एनबन्यतरस्यामदूरेऽपञ्चम्याः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में एनप् विकल्प से होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("एनप्"), vibhasha = true, blocks = setOf("5.3.28", "5.3.27", "5.3.39", "5.3.34"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उत्तर", "अधर", "दक्षिण") && state.says(DerivationalEnvironment.ADURA) && !state.says(DerivationalEnvironment.PANCAMYARTHA)
}
