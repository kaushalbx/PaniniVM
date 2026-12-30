package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.15 स्थण्डिलाच्छयितरि व्रते: स्थाण्डिल. */
object SthandilacchayitariSutra : TaddhitaAffixSutra(
    "4.2.15", "स्थण्डिलाच्छयितरि व्रते",
    "स्थण्डिल से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.SHAYITR_VRATA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("स्थण्डिल")
}
