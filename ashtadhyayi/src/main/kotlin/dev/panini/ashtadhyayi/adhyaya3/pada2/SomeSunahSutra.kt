package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.90 सोमे सुञः: सोमसुत्. */
object SomeSunahSutra : KrtAffixSutra(
    "3.2.90", "सोमे सुञः",
    "भूत में सोम उपपद रहते सु से क्विप् होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्विप्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("सोम") && it.root("सु")
}
