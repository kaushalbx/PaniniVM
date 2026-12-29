package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.117 तुन्दादिभ्य इलच्च: तुन्दिल, तुन्दिन्, तुन्दिक, तुन्दवत्. */
object TundadibhyaIlacCaSutra : TaddhitaAffixSutra(
    "5.2.117", "तुन्दादिभ्य इलच्च",
    "तुन्द आदि से मत्वर्थ में इलच् भी होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इलच्", "इनिँ", "ठन्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(184)
}
