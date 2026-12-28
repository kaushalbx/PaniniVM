package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.6 प्रे दाज्ञः: सर्वप्रद, पथिप्रज्ञ. */
object PreDajnahSutra : KrtAffixSutra(
    "3.2.6", "प्रे दाज्ञः",
    "प्र-पूर्वक दा और ज्ञा से कर्म उपपद रहते क होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.pre == "प्र" && it.root("दा", "ज्ञा")
}
