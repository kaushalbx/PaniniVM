package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.107: कच्छुर, one with the itch. */
object KacchvaHrasvatvamVartika : TaddhitaAffixSutra(
    "vartika:5.2.107:kacchva-hrasvatvam", "कच्छ्वा ह्रस्वत्वं च",
    "कच्छू से मत्वर्थ में र होता है और ह्रस्व होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("र"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कच्छू")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "कच्छु")
}
