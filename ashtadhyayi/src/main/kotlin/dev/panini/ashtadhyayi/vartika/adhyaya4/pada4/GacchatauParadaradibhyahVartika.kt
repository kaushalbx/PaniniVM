package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.1: पारदारिक, गौरुतल्पिक. */
object GacchatauParadaradibhyahVartika : TaddhitaAffixSutra(
    "vartika:4.4.1:paradaradi", "गच्छतौ परदारादिभ्यः",
    "परदार, गुरुतल्प से वह उसके पास जाता है अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.GACCHATI), listOf("ठक्"), blocks = setOf("4.3.85", "4.2.114"), ungoverned = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परदार", "गुरुतल्प")
}
