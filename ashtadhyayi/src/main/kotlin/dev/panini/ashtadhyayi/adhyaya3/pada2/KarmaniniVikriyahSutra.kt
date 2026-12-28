package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.93 कर्मणीनि विक्रियः: सोमविक्रयिन्, रसविक्रयिन्. */
object KarmaniniVikriyahSutra : KrtAffixSutra(
    "3.2.93", "कर्मणीनि विक्रियः",
    "भूत में कर्म उपपद रहते वि-क्री से इनि होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("इनिँ"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.pre == "वि" && it.root("क्री")
}
