package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.126 अश्विमानण्: आश्विन. */
object AshvimananSutra : TaddhitaAffixSutra(
    "4.4.126", "अश्विमानण्",
    "अश्विमत् से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.ISHTAKA), listOf("अण्"), blocks = setOf("4.4.125"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अश्विमत्") && state.says(DerivationalEnvironment.CHANDAS)

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "अश्विमत्" -> state.stemBecomes(stem, "अश्विन्")
        else -> state
    }
}
