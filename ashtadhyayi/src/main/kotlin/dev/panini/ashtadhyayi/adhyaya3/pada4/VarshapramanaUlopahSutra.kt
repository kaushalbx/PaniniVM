package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.32 वर्षप्रमाण ऊलोपश्चास्यान्यतरस्याम्: गोष्पदपूरं वृष्टो देवः, गोष्पदप्रं वृष्टो देवः. */
object VarshapramanaUlopahSutra : KrtAffixSutra(
    "3.4.32", "वर्षप्रमाण ऊलोपश्चास्यान्यतरस्याम्",
    "वर्षा का प्रमाण बताने में पूरि से णमुल् होता है और ऊ का लोप विकल्प से।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.nic && it.root("पूर्") && it.karman && !it.up("चर्म", "चर्मन्", "उदर")
    override fun rootForms(ask: KrtAsk, affix: String) = listOf(null, "प्र्")
}
