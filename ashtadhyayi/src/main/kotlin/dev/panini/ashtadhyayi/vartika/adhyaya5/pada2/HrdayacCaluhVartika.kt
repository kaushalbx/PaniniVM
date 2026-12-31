package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.122: हृदयालु. */
object HrdayacCaluhVartika : TaddhitaAffixSutra(
    "vartika:5.2.122:hrdayac-caluh", "हृदयाच्चालुरन्यतरस्याम्",
    "हृदय से मत्वर्थ में चालु विकल्प से होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("चालु"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हृदय")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state
}
