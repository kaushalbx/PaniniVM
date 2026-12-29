package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.83 कुल्माषादञ्: कौल्माष. */
object KulmashadAnSutra : TaddhitaAffixSutra(
    "5.2.83", "कुल्माषादञ्",
    "कुल्माष से, वह इसमें प्रायः खाया जाता है इस अर्थ में, अञ् होता है।",
    setOf(DerivationalMeaning.PRAYENA_ANNA), listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुल्माष")
}
