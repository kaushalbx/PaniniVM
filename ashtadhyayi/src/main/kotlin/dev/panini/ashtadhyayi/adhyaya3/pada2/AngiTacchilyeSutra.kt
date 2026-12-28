package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.11 आङि ताच्छील्ये: पुष्पाहर, फलाहर. */
object AngiTacchilyeSutra : KrtAffixSutra(
    "3.2.11", "आङि ताच्छील्ये",
    "आङ्-पूर्वक हृ से शील अर्थ में कर्म उपपद रहते अच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("अच्"), bars = setOf("3.2.78"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("हृ") && it.pre == "आङ्"
}
