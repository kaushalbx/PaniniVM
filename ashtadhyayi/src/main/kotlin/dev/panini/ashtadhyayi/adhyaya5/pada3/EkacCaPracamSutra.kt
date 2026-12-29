package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.94 एकाच्च प्राचाम्: एकतर, एकतम. */
object EkacCaPracamSutra : TaddhitaAffixSutra(
    "5.3.94", "एकाच्च प्राचाम्",
    "एक से, चुनने में, डतरच् और डतमच् होते हैं।",
    setOf(DerivationalMeaning.NIRDHARANA_DVAYOH, DerivationalMeaning.NIRDHARANA_BAHUNAM), listOf("डतरच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("एक")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (state.context.requestedMeaning == DerivationalMeaning.NIRDHARANA_DVAYOH) "डतरच्" else "डतमच्")
}
