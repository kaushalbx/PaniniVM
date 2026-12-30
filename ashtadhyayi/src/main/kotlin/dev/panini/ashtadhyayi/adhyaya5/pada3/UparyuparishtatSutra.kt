package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.31 उपर्युपरिष्टात्: उपरि, उपरिष्टात्. */
object UparyuparishtatSutra : TaddhitaAffixSutra(
    "5.3.31", "उपर्युपरिष्टात्",
    "ऊर्ध्व से सूत्र के अर्थ में रिल् और रिष्टातिल् होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("रिल्", "रिष्टातिँल्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ऊर्ध्व")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "ऊर्ध्व" -> state.stemBecomes(stem, "उप")
        else -> state
    }
}
