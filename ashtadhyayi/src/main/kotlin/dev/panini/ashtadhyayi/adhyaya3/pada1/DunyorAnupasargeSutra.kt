package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.142 दुन्योरनुपसर्गे: दावः, नायः; but प्रदवः, प्रणयः. */
object DunyorAnupasargeSutra : KrtAffixSutra(
    "3.1.142", "दुन्योरनुपसर्गे",
    "उपसर्गरहित दु और नी से ण होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.root("दु", "नी") && it.pres.isEmpty()
}
