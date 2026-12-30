package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.34 निमूलसमूलयोः कषः: निमूलकाषं कषति, समूलकाषं कषति. */
object NimulasamulayohKashahSutra : KrtAffixSutra(
    "3.4.34", "निमूलसमूलयोः कषः",
    "निमूल, समूल उपपद रहते कष् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("कष्") && it.up("निमूल", "समूल")
}
