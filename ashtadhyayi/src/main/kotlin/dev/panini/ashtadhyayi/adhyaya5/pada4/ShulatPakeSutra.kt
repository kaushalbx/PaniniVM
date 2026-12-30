package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.65 शूलात् पाके: शूला. */
object ShulatPakeSutra : TaddhitaAffixSutra(
    "5.4.65", "शूलात् पाके",
    "शूल से सूत्र के अर्थ में डाच् होता है।",
    setOf(DerivationalMeaning.KRNO_YOGA), listOf("डाच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शूल")
}
