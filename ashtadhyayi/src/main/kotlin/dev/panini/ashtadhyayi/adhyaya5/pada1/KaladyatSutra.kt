package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.107 कालाद्यत्: काल्य. */
object KaladyatSutra : TaddhitaAffixSutra(
    "5.1.107", "कालाद्यत्",
    "काल से इसका समय आ गया है के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.PRAPTAM), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("काल")
}
