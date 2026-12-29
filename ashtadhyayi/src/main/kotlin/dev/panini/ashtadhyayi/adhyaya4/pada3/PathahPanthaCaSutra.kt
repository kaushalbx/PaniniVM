package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.29 पथः पन्थ च: पन्थक. */
object PathahPanthaCaSutra : TaddhitaAffixSutra(
    "4.3.29", "पथः पन्थ च",
    "पथिन् से प्रकृत अर्थ में वुन् होता है।",
    setOf(DerivationalMeaning.JATA), listOf("वुन्"), blocks = setOf("4.2.114", "4.3.11", "4.3.16", "4.3.25"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पथिन्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "पथिन्" -> state.stemBecomes(stem, "पन्थ")
        else -> state
    }
}
