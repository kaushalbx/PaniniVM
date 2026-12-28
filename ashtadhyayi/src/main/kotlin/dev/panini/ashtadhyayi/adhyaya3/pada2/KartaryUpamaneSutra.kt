package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.79 कर्तर्युपमाने: उष्ट्रक्रोशिन्, ध्वाङ्क्षराविन्. */
object KartaryUpamaneSutra : KrtAffixSutra(
    "3.2.79", "कर्तर्युपमाने",
    "उपमान-कर्ता उपपद रहते धातु से णिनि होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("णिनिँ"),
) {
    override fun applies(it: KrtAsk) = it.upamana
}
