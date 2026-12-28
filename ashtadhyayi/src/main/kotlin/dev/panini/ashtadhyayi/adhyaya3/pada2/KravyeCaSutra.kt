package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.69 क्रव्ये च: क्रव्याद्. */
object KravyeCaSutra : KrtAffixSutra(
    "3.2.69", "क्रव्ये च",
    "क्रव्य उपपद रहते अद् से विट् ही होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("विट्"), bars = setOf("3.2.68"),
) {
    override fun applies(it: KrtAsk) = it.up("क्रव्य") && it.root("अद्")
}
