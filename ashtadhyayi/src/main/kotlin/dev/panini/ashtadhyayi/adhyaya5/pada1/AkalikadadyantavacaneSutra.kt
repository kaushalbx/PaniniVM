package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.114 आकालिकडाद्यन्तवचने: आकालिक. */
object AkalikadadyantavacaneSutra : TaddhitaAffixSutra(
    "5.1.114", "आकालिकडाद्यन्तवचने",
    "समानकाल से सूत्र के अर्थ में इकट् होता है।",
    setOf(DerivationalMeaning.ADYANTA), listOf("इकट्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समानकाल")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "समानकाल" -> state.stemBecomes(stem, "आकाल")
        else -> state
    }
}
