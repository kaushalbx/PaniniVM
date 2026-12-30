package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.73 अधिकम्: अधिक. */
object AdhikamSutra : TaddhitaAffixSutra(
    "5.2.73", "अधिकम्",
    "अध्यारूढ से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अध्यारूढ")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "अध्यारूढ" -> state.stemBecomes(stem, "अधि")
        else -> state
    }
}
