package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.29 उन्न्योर्ग्रः: उद्गार, निगार. */
object UnnyorGrahSutra : KrtAffixSutra(
    "3.3.29", "उन्न्योर्ग्रः",
    "उद्, नि-पूर्वक गॄ से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("उद्", "नि") && it.root("गॄ")
}
