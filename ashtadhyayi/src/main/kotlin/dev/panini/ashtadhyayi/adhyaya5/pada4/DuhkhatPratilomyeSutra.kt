package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.64 दुःखात् प्रातिलोम्ये: दुःखा. */
object DuhkhatPratilomyeSutra : TaddhitaAffixSutra(
    "5.4.64", "दुःखात् प्रातिलोम्ये",
    "दुःख से सूत्र के अर्थ में डाच् होता है।",
    setOf(DerivationalMeaning.KRNO_YOGA), listOf("डाच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दुःख")
}
