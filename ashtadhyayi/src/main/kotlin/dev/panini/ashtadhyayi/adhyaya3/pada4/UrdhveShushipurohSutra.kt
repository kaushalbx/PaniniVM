package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.44 ऊर्ध्वे शुषिपूरोः: ऊर्ध्वशोषं शुष्यति, ऊर्ध्वपूरं पूर्यते. */
object UrdhveShushipurohSutra : KrtAffixSutra(
    "3.4.44", "ऊर्ध्वे शुषिपूरोः",
    "ऊर्ध्व कर्ता उपपद रहते शुष् और पूर् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.up("ऊर्ध्व") && it.root("शुष्", "पूर्")
}
