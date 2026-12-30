package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.146 गस्थकन्: गाथकः, गाथिका. */
object GasThakanSutra : KrtAffixSutra(
    "3.1.146", "गस्थकन्",
    "शिल्पी अर्थ में गै से थकन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("थकन्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.SHILPIN) && it.root("गै")
}
