package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.8 अजाविभ्यां थ्यन्: अजथ्य, अविथ्य. */
object AjavibhyamThyanSutra : TaddhitaAffixSutra(
    "5.1.8", "अजाविभ्यां थ्यन्",
    "अज, अवि से सूत्र के अर्थ में थ्यन् होता है।",
    setOf(DerivationalMeaning.HITA), listOf("थ्यन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अज", "अवि")
}
