package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.32 पश्चात्: पश्चात्, दक्षिणपश्चात्, उत्तरपश्चात्. Vārttika: `ArdhottarapadasyaPashcabhavaVartika`. */
object PashcatSutra : TaddhitaAffixSutra(
    "5.3.32", "पश्चात्",
    "अपर, दक्षिणापर, उत्तरापर से सूत्र के अर्थ में आति होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("आतिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अपर", "दक्षिणापर", "उत्तरापर")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "अपर" -> state.stemBecomes(stem, "पश्च")
        "दक्षिणापर" -> state.stemBecomes(stem, "दक्षिणपश्च")
        "उत्तरापर" -> state.stemBecomes(stem, "उत्तरपश्च")
        else -> state
    }
}
