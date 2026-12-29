package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.70 स्थालीबिलात्: स्थालीबिलीय, स्थालीबिल्य. */
object SthalibilatSutra : TaddhitaAffixSutra(
    "5.1.70", "स्थालीबिलात्",
    "स्थालीबिल से प्रकृत अर्थ में छ और यत् होता है।",
    setOf(DerivationalMeaning.ARHATI), listOf("छ", "यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("स्थालीबिल")
}
