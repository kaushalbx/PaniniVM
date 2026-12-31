package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** Vārttika on 4.3.120: आग्नीध्र, the shelter of the priest who kindles the fire. */
object AgnidhahSharaneVartika : TaddhitaAffixSutra(
    "vartika:4.3.120:agnidhah-sharane", "अग्नीधः शरणे रञ् भं च",
    "अग्नीध् से उसके घर के अर्थ में रञ् होता है और अङ्ग भ होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("रञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अग्नीध्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.withSamjnas(setOf(SamjnaAssignment(stem.id, Samjna.BHA)))
}
