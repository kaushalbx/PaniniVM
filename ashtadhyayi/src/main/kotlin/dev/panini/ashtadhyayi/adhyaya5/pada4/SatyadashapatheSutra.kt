package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.66 सत्यादशपथे: सत्या. */
object SatyadashapatheSutra : TaddhitaAffixSutra(
    "5.4.66", "सत्यादशपथे",
    "सत्य से सूत्र के अर्थ में डाच् होता है।",
    setOf(DerivationalMeaning.KRNO_YOGA), listOf("डाच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सत्य")
}
