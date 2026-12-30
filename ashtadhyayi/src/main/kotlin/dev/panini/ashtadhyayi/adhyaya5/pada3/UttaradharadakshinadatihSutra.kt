package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.34 उत्तराधरदक्षिणादातिः: उत्तरात्, उत्तरतः, अधरात्, अधस्तात्, अधः, दक्षिणात्. */
object UttaradharadakshinadatihSutra : TaddhitaAffixSutra(
    "5.3.34", "उत्तराधरदक्षिणादातिः",
    "उत्तर, अधर, दक्षिण से सूत्र के अर्थ में आति विकल्प से होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("आतिँ"), vibhasha = true, blocks = setOf("5.3.28", "5.3.27", "5.3.39"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उत्तर", "अधर", "दक्षिण")
}
