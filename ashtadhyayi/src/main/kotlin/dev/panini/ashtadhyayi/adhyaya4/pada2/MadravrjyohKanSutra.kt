package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.131 मद्रवृज्योः कन्: मद्रक, वृजिक. */
object MadravrjyohKanSutra : TaddhitaAffixSutra(
    "4.2.131", "मद्रवृज्योः कन्",
    "मद्र और वृजि से शैषिक अर्थों में कन् होता है।",
    TaddhitaArtha.shaishika, listOf("कन्"), blocks = setOf("4.2.125", "4.2.124"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मद्र", "वृजि")
}
