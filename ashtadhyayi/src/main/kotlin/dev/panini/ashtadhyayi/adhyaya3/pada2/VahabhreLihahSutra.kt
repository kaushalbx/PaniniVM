package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.32 वहाभ्रे लिहः: वहंलिह, अभ्रंलिह. */
object VahabhreLihahSutra : KrtAffixSutra(
    "3.2.32", "वहाभ्रे लिहः",
    "वह और अभ्र उपपद रहते लिह् से खश् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("वह", "अभ्र") && it.root("लिह्")
}
