package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.71 ब्राह्मणकोष्णिके संज्ञायाम्: ब्राह्मणक, उष्णिक. */
object BrahmanakoshnikeSutra : TaddhitaAffixSutra(
    "5.2.71", "ब्राह्मणकोष्णिके संज्ञायाम्",
    "ब्राह्मण, अल्पान्न से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.MATVARTHA_SAMJNA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ब्राह्मण", "अल्पान्न")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "अल्पान्न" -> state.stemBecomes(stem, "उष्णि")
        else -> state
    }
}
