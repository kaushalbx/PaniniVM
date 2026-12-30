package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.10 स्थानान्ताद्विभाषा सस्थानेनेति चेत्: पितृस्थानीय, पितृस्थान, मातृस्थानीय, मातृस्थान, राजस्थानीय, राजस्थान. */
object SthanantadvibhashaSutra : TaddhitaAffixSutra(
    "5.4.10", "स्थानान्ताद्विभाषा सस्थानेनेति चेत्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में छ विकल्प से होता है।",
    setOf(DerivationalMeaning.SASTHANA), listOf("छ"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("स्थान")
}
