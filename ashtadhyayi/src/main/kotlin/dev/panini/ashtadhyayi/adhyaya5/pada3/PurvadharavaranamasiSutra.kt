package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.39 पूर्वाधरावराणामसि पुरधवश्चैषाम्: पुरः, पुरस्तात्, अवः, अवरतः, अवस्तात्, अवरस्तात्. */
object PurvadharavaranamasiSutra : TaddhitaAffixSutra(
    "5.3.39", "पूर्वाधरावराणामसि पुरधवश्चैषाम्",
    "पूर्व, अधर, अवर से सूत्र के अर्थ में असि विकल्प से होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("असिँ"), vibhasha = true, blocks = setOf("5.3.27", "5.3.29"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्व", "अधर", "अवर")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "पूर्व" -> state.stemBecomes(stem, "पुर्")
        "अधर" -> state.stemBecomes(stem, "अध्")
        "अवर" -> state.stemBecomes(stem, "अव्")
        else -> state
    }
}
