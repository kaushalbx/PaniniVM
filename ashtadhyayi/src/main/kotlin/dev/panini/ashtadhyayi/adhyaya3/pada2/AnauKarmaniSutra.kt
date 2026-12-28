package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.100 अनौ कर्मणि: स्त्र्यनुज. */
object AnauKarmaniSutra : KrtAffixSutra(
    "3.2.100", "अनौ कर्मणि",
    "भूत में कर्म उपपद रहते अनु-जन् से ड होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("ड"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.pre == "अनु" && it.root("जन्")
}
