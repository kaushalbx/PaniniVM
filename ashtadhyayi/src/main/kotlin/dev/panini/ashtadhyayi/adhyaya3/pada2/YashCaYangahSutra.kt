package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.176 यश्च यङः: यायावर. */
object YashCaYangahSutra : KrtAffixSutra(
    "3.2.176", "यश्च यङः",
    "यङन्त या से शील अर्थ में वरच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("वरच्"),
) {
    override fun applies(it: KrtAsk) = it.sanadi == "यङ्" && it.root("या")

    override val takesSanadi get() = true
}
