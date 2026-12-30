package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.108 कलापिनोऽण्: कालाप. */
object KalapinonSutra : TaddhitaAffixSutra(
    "4.3.108", "कलापिनोऽण्",
    "कलापिन् से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.PROKTA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कलापिन्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "कलापिन्" -> state.stemBecomes(stem, "कलाप")
        else -> state
    }
}
