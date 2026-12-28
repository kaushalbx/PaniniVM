package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.67 मदोऽनुपसर्गे: मद. */
object MadoAnupasargeSutra : KrtAffixSutra(
    "3.3.67", "मदोऽनुपसर्गे",
    "उपसर्ग-रहित मद् से अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("मद्")
}
