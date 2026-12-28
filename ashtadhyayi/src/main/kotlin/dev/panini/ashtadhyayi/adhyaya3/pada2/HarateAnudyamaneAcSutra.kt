package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.9 हरतेरनुद्यमनेऽच्: अंशहर, रिक्थहर. */
object HarateAnudyamaneAcSutra : KrtAffixSutra(
    "3.2.9", "हरतेरनुद्यमनेऽच्",
    "उठाने से भिन्न अर्थ में हृ से कर्म उपपद रहते अच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("हृ") && it.says(ANUDYAMANA)
}
