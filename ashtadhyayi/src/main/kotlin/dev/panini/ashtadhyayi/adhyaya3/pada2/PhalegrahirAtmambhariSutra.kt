package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.26 फलेग्रहिरात्मम्भरिश्च: फलेग्रहि, आत्मम्भरि. */
object PhalegrahirAtmambhariSutra : KrtAffixSutra(
    "3.2.26", "फलेग्रहिरात्मम्भरिश्च",
    "फलेग्रहि और आत्मम्भरि निपातन हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("इन्"),
) {
    override fun applies(it: KrtAsk) = it.karman && (it.up("फल") && it.root("ग्रह्") || it.up("आत्मन्") && it.root("भृ"))

    override fun upapadaForm(ask: KrtAsk): String? = if (ask.up("फल")) "फले" else "आत्मम्"
}
