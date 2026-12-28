package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.109 केशाद्वोऽन्यतरस्याम्: केशव / केशिन् / केशिक / केशवत्. */
object KeshadVoAnyatarasyamSutra : TaddhitaAffixSutra(
    "5.2.109", "केशाद्वोऽन्यतरस्याम्",
    "केश से मत्वर्थ में व विकल्प से होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("व"), vibhasha = true, blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("केश")
}
