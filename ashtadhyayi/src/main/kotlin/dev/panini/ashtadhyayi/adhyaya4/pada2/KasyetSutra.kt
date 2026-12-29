package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.25 कस्येत्: काय, for प्रजापति, who is called क. */
object KasyetSutra : TaddhitaAffixSutra(
    "4.2.25", "कस्येत्",
    "देवता अर्थ में क को इकार और अण् होता है।",
    setOf(DerivationalMeaning.DEVATA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("क")
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "कि")
}
