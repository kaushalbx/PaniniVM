package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.108 मद्रेभ्योऽञ्: पौर्वमद्र, आपरमद्र. */
object MadrebhyonSutra : TaddhitaAffixSutra(
    "4.2.108", "मद्रेभ्योऽञ्",
    "पूर्वमद्र, अपरमद्र से शैषिक अर्थ में अञ् होता है।",
    TaddhitaArtha.shaishika, listOf("अञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्वमद्र", "अपरमद्र")
}
