package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.24 स्तम्बशकृतोरिन्: स्तम्बकरि (rice), शकृत्करि (a calf). */
object StambashakrtorInSutra : KrtAffixSutra(
    "3.2.24", "स्तम्बशकृतोरिन्",
    "स्तम्ब और शकृत् कर्म उपपद रहते कृ से इन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("इन्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("स्तम्ब", "शकृत्") && it.root("कृ")
}
