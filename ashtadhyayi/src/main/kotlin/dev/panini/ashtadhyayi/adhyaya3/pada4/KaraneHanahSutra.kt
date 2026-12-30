package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.37 करणे हनः: पाणिघातं वेदिं हन्ति, पादघातं भूमिं हन्ति. */
object KaraneHanahSutra : KrtAffixSutra(
    "3.4.37", "करणे हनः",
    "करण उपपद रहते हन् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karana && it.root("हन्") && it.pres.isEmpty()
}
