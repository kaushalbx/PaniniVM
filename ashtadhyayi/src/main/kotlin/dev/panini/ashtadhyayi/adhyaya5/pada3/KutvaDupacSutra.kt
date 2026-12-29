package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.89 कुत्वा डुपच्: कुतुप. */
object KutvaDupacSutra : TaddhitaAffixSutra(
    "5.3.89", "कुत्वा डुपच्",
    "कुतू से छोटे के अर्थ में डुपच् होता है।",
    setOf(DerivationalMeaning.HRASVA), listOf("डुपच्"), blocks = setOf("5.3.86"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुतू")
}
