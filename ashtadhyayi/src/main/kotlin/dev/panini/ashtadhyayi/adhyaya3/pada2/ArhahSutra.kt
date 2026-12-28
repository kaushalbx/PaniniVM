package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.12 अर्हः: पूजार्ह, गन्धार्ह. */
object ArhahSutra : KrtAffixSutra(
    "3.2.12", "अर्हः",
    "अर्ह् से कर्म उपपद रहते अच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("अर्ह्")
}
