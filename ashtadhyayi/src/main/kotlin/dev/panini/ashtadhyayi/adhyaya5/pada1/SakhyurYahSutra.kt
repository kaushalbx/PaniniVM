package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.126 सख्युर्यः: सख्य; दूत्य, वणिज्य by its vārttika. */
object SakhyurYahSutra : TaddhitaAffixSutra(
    "5.1.126", "सख्युर्यः",
    "सखि से भाव-कर्म में य होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("य"), vibhasha = true, blocks = setOf("5.1.131"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सखि", "दूत", "वणिज्")
}
