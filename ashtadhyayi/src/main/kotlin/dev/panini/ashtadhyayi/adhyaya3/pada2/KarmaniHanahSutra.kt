package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.86 कर्मणि हनः: पितृव्यघातिन्, मातुलघातिन्. */
object KarmaniHanahSutra : KrtAffixSutra(
    "3.2.86", "कर्मणि हनः",
    "भूत में कर्म उपपद रहते हन् से णिनि होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("णिनिँ"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("हन्")
}
