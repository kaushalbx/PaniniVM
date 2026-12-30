package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.62 निष्कुलान्निष्कोषणे: निष्कुला. */
object NishkulannishkoshaneSutra : TaddhitaAffixSutra(
    "5.4.62", "निष्कुलान्निष्कोषणे",
    "निष्कुल से सूत्र के अर्थ में डाच् होता है।",
    setOf(DerivationalMeaning.KRNO_YOGA), listOf("डाच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("निष्कुल")
}
