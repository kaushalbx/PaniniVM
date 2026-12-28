package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.87 ब्रह्मभ्रूणवृत्रेषु क्विप्: ब्रह्महन्, भ्रूणहन्, वृत्रहन्. */
object BrahmabhrunavrtreshuKvipSutra : KrtAffixSutra(
    "3.2.87", "ब्रह्मभ्रूणवृत्रेषु क्विप्",
    "भूत में ब्रह्मन्, भ्रूण, वृत्र उपपद रहते हन् से क्विप् होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्विप्"), bars = setOf("3.2.86"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("हन्") && it.up("ब्रह्मन्", "भ्रूण", "वृत्र")
}
