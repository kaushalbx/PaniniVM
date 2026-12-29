package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.130 आरगुदीचाम्. */
object AragudicamSutra : TaddhitaAffixSutra(
    "4.1.130", "आरगुदीचाम्",
    "गोधा से प्रकृत अर्थ में आरक् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("आरक्"), vibhasha = true, blocks = setOf("4.1.129", "4.1.120"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गोधा")
}
