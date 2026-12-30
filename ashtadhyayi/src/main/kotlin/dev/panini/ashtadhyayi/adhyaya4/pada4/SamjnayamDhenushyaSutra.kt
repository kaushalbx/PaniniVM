package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.89 संज्ञायां धेनुष्या: धेनुष्य. */
object SamjnayamDhenushyaSutra : TaddhitaAffixSutra(
    "4.4.89", "संज्ञायां धेनुष्या",
    "धेनु से सूत्र के अर्थ में य होता है।",
    setOf(DerivationalMeaning.DHENU_BANDHA), listOf("य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("धेनु")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "धेनु" -> state.stemBecomes(stem, "धेनुष्")
        else -> state
    }
}
