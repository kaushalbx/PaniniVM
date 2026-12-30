package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.23 हैयङ्गवीनं संज्ञायाम्: हैयङ्गवीन. */
object HaiyangavinamSamjnayamSutra : TaddhitaAffixSutra(
    "5.2.23", "हैयङ्गवीनं संज्ञायाम्",
    "ह्योगोदोह से सूत्र के अर्थ में खञ् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ह्योगोदोह") && state.says(DerivationalEnvironment.SAMJNA)

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "ह्योगोदोह" -> state.stemBecomes(stem, "हियङ्गु")
        else -> state
    }
}
