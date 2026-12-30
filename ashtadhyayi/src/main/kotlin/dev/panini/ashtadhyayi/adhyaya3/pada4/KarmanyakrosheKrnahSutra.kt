package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.25 कर्मण्याक्रोशे कृञः खमुञ्: चोरंकारमाक्रोशति, दस्युंकारमाक्रोशति. */
object KarmanyakrosheKrnahSutra : KrtAffixSutra(
    "3.4.25", "कर्मण्याक्रोशे कृञः खमुञ्",
    "निन्दा में कर्म उपपद रहते कृ से खमुञ् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("खमुञ्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("कृ") && it.says(DerivationalEnvironment.AKROSHA)
}
