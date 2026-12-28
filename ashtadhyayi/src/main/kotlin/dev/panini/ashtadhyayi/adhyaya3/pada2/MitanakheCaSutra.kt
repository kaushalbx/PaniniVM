package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.34 मितनखे च: मितम्पच, नखम्पच. */
object MitanakheCaSutra : KrtAffixSutra(
    "3.2.34", "मितनखे च",
    "मित और नख उपपद रहते पच् से खश् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("पच्") && it.up("मित", "नख")
}
