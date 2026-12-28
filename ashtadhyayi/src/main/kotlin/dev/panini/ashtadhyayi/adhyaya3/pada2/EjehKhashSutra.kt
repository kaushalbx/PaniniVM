package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.28 एजेः खश्: जनमेजय, अङ्गमेजय. */
object EjehKhashSutra : KrtAffixSutra(
    "3.2.28", "एजेः खश्",
    "ण्यन्त एज् से कर्म उपपद रहते खश् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("एज्") && it.nic
}
