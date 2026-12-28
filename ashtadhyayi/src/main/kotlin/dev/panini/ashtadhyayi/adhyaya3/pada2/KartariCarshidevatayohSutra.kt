package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.186 कर्तरि चर्षिदेवतयोः: पवित्र, by which one is purified (a ṛṣi), or who purifies (a deity). */
object KartariCarshidevatayohSutra : KrtAffixSutra(
    "3.2.186", "कर्तरि चर्षिदेवतयोः",
    "पू से ऋषि में करण और देवता में कर्ता अर्थ में इत्र होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.KARTR),
    affixes = listOf("इत्र"), bars = setOf("3.2.185"),
) {
    override fun applies(it: KrtAsk) = it.root("पू") && it.says(if (it.meaning == DerivationalMeaning.KARTR) DEVATA_KARTR else RSHI)
}
