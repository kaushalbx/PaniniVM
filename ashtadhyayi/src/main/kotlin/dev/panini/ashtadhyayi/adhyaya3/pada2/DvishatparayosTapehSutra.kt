package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.39 द्विषत्परयोस्तापेः: द्विषन्तप, परन्तप. */
object DvishatparayosTapehSutra : KrtAffixSutra(
    "3.2.39", "द्विषत्परयोस्तापेः",
    "द्विषत् और पर उपपद रहते ण्यन्त तप् से खच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("द्विषत्", "पर") && it.root("तप्") && it.nic
}
