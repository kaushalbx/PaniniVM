package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.166 यजजपदशां यङः: यायजूक, जञ्जपूक, दन्दशूक. */
object YajajapadashamYangahSutra : KrtAffixSutra(
    "3.2.166", "यजजपदशां यङः",
    "यङन्त यज्, जप्, दंश् से शील अर्थ में ऊक होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("ऊक"),
) {
    override fun applies(it: KrtAsk) = it.sanadi == "यङ्" && it.root("यज्", "जप्", "दंश्")

    override val takesSanadi get() = true
}
