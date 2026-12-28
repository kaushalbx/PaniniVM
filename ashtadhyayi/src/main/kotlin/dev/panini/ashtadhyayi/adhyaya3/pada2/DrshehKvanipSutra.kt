package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.94 दृशेः क्वनिप्: मेरुदृश्वन्, परलोकदृश्वन्. */
object DrshehKvanipSutra : KrtAffixSutra(
    "3.2.94", "दृशेः क्वनिप्",
    "भूत में कर्म उपपद रहते दृश् से क्वनिप् होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्वनिँप्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("दृश्")
}
