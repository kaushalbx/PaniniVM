package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.131 सुखादिभ्यश्च: सुखिन्, दुःखिन्. */
object SukhadibhyashCaSutra : TaddhitaAffixSutra(
    "5.2.131", "सुखादिभ्यश्च",
    "सुखादि से मत्वर्थ में इनि ही होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ"), blocks = setOf("5.2.115", "5.2.116"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(186)
}
