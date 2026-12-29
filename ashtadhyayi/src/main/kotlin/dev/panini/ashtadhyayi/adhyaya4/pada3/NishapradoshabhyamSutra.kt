package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.14 निशाप्रदोषाभ्यां च: नैशिक, नैश, प्रादोषिक, प्रादोष. */
object NishapradoshabhyamSutra : TaddhitaAffixSutra(
    "4.3.14", "निशाप्रदोषाभ्यां च",
    "निशा, प्रदोष से शैषिक अर्थ में ठञ् विकल्प से होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), vibhasha = true, blocks = setOf("4.2.114", "4.3.11", "4.3.16", "4.3.25"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("निशा", "प्रदोष")
}
