package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.31 उदि कूले रुजिवहोः: कूलमुद्रुज, कूलमुद्वह. */
object UdiKuleRujivahohSutra : KrtAffixSutra(
    "3.2.31", "उदि कूले रुजिवहोः",
    "कूल उपपद रहते उद्-पूर्वक रुज्, वह् से खश् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("कूल") && it.pre == "उद्" && it.root("रुज्", "वह्")
}
