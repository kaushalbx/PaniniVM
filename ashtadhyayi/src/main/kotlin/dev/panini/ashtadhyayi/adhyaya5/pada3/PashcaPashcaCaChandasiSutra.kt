package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.33 पश्च पश्चा च छन्दसि: पश्च, पश्चा, पश्चात्. */
object PashcaPashcaCaChandasiSutra : TaddhitaAffixSutra(
    "5.3.33", "पश्च पश्चा च छन्दसि",
    "अपर से सूत्र के अर्थ में अ और आ विकल्प से होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("अ", "आ"), vibhasha = true, blocks = setOf("5.3.32"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अपर") && state.says(DerivationalEnvironment.CHANDAS)

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "अपर" -> state.stemBecomes(stem, "पश्च")
        else -> state
    }
}
