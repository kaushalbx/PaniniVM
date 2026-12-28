package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.61 व्यधजपोरनुपसर्गे: व्यध, जप. */
object VyadhajaporAnupasargeSutra : KrtAffixSutra(
    "3.3.61", "व्यधजपोरनुपसर्गे",
    "उपसर्ग-रहित व्यध्, जप् से अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.upapada == null && it.root("व्यध्", "जप्")
}
