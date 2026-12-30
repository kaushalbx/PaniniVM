package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.61 सपत्रनिष्पत्रादतिव्यथने: सपत्रा, निष्पत्रा. */
object SapatranishpatradativyathaneSutra : TaddhitaAffixSutra(
    "5.4.61", "सपत्रनिष्पत्रादतिव्यथने",
    "सपत्र, निष्पत्र से सूत्र के अर्थ में डाच् होता है।",
    setOf(DerivationalMeaning.KRNO_YOGA), listOf("डाच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सपत्र", "निष्पत्र")
}
