package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.62 छत्त्रादिभ्यो णः: छात्र. */
object ChattradibhyoNahSutra : TaddhitaAffixSutra(
    "4.4.62", "छत्त्रादिभ्यो णः",
    "छत्रादि से शील अर्थ में ण होता है।",
    setOf(DerivationalMeaning.SHILA), listOf("ण"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(142) || stem.isIn("छत्र", "छत्त्र")
}
