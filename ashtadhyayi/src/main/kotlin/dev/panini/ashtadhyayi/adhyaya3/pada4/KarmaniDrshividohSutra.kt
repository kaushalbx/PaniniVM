package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.29 कर्मणि दृशिविदोः साकल्ये: कन्यादर्शं वरयति, ब्राह्मणवेदं भोजयति. */
object KarmaniDrshividohSutra : KrtAffixSutra(
    "3.4.29", "कर्मणि दृशिविदोः साकल्ये",
    "सम्पूर्णता में कर्म उपपद रहते दृश् और विद् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("दृश्", "विद्")
}
