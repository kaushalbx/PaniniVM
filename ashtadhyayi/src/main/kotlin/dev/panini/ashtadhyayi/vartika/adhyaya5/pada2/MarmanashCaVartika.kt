package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.122: मर्माविन्. */
object MarmanashCaVartika : TaddhitaAffixSutra(
    "vartika:5.2.122:marmanash-ca", "मर्मणश्चेति वक्तव्यम्",
    "मर्मन् से मत्वर्थ में विनि होता है और दीर्घ होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("विनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मर्मन्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "मर्मा")
}
