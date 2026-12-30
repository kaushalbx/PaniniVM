package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.67 मद्रात् परिवापणे: मद्रा, भद्रा. */
object MadratParivapaneSutra : TaddhitaAffixSutra(
    "5.4.67", "मद्रात् परिवापणे",
    "मद्र, भद्र से सूत्र के अर्थ में डाच् होता है।",
    setOf(DerivationalMeaning.KRNO_YOGA), listOf("डाच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मद्र", "भद्र")
}
