package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.68 अदोऽनन्ने: आमाद्, सस्याद्, अन्नाद. */
object AdoAnanneSutra : KrtAffixSutra(
    "3.2.68", "अदोऽनन्ने",
    "अन्न से भिन्न उपपद रहते अद् से विट् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("विट्"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && !it.up("अन्न") && it.root("अद्")
}
