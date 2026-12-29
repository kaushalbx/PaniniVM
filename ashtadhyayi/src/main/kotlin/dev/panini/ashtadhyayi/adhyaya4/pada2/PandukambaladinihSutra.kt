package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.11 पाण्डुकम्बलादिनिः: पाण्डुकम्बलिन्. */
object PandukambaladinihSutra : TaddhitaAffixSutra(
    "4.2.11", "पाण्डुकम्बलादिनिः",
    "पाण्डुकम्बल से प्रकृत अर्थ में इनिँ होता है।",
    setOf(DerivationalMeaning.PARIVRTA), listOf("इनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पाण्डुकम्बल")
}
