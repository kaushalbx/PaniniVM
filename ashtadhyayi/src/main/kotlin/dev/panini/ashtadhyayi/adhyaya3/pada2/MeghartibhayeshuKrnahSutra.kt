package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.43 मेघर्तिभयेषु कृञः: मेघङ्कर, भयङ्कर, अभयङ्कर. */
object MeghartibhayeshuKrnahSutra : KrtAffixSutra(
    "3.2.43", "मेघर्तिभयेषु कृञः",
    "मेघ, ऋति, भय उपपद रहते कृ से खच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("मेघ", "ऋति", "भय", "अभय") && it.root("कृ")
}
