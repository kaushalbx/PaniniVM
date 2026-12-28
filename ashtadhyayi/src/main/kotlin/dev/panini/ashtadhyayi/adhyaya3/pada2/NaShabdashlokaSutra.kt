package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.23 न शब्दश्लोककलहगाथावैरचाटुसूत्रमन्त्रपदेषु: the ट of 3.2.20 does not come, so अण् stays: शब्दकार, श्लोककार. */
object NaShabdashlokaSutra : KrtAffixSutra(
    "3.2.23", "न शब्दश्लोककलहगाथावैरचाटुसूत्रमन्त्रपदेषु",
    "शब्द आदि उपपद रहते कृ से ट नहीं होता, अण् ही होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अण्"), bars = setOf("3.2.20"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("कृ") && it.up("शब्द", "श्लोक", "कलह", "गाथा", "वैर", "चाटु", "सूत्र", "मन्त्र", "पद")
}
