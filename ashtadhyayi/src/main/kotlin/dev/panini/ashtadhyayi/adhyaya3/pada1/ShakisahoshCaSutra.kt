package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.99 शकिसहोश्च: शक्यम्, सह्यम्. */
object ShakisahoshCaSutra : KrtAffixSutra(
    "3.1.99", "शकिसहोश्च",
    "शक् और सह् से यत् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("यत्"),
) {
    override fun applies(it: KrtAsk) = !it.nic && it.root("शक्", "सह्")
}
