package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.120 विभाषा कृवृषोः: कृत्यम्, कार्यम्; वृष्यम्, वर्ष्यम्. */
object VibhashaKrvrshohSutra : KrtAffixSutra(
    "3.1.120", "विभाषा कृवृषोः",
    "कृ और वृष् से विकल्प से क्यप् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"), vibhasha = true, bars = setOf("3.1.110"),
) {
    override fun applies(it: KrtAsk) = it.root("कृ", "वृष्") && !it.nic
}
