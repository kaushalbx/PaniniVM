package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.17 भिक्षासेनादायेषु च: भिक्षाचर, सेनाचर, आदायचर. */
object BhikshasenadayeshuCaSutra : KrtAffixSutra(
    "3.2.17", "भिक्षासेनादायेषु च",
    "भिक्षा, सेना, आदाय उपपद रहते चर् से ट होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ट"),
) {
    override fun applies(it: KrtAsk) = it.up("भिक्षा", "सेना", "आदाय") && it.root("चर्")
}
