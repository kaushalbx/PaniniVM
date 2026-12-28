package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.88 बहुलं छन्दसि: मातृहन्, or मातृघात with अण्. */
object BahulamChandasiSutra : KrtAffixSutra(
    "3.2.88", "बहुलं छन्दसि",
    "छन्द में भूत अर्थ में कर्म उपपद रहते हन् से बहुल रूप से क्विप् होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्विप्", "अण्"), bars = setOf("3.2.86", "3.2.87"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.says(CHANDAS) && it.root("हन्")
}
