package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.122 अमावस्यदन्यतरस्याम्: अमावास्या, अमावस्या: सह वसतोऽस्मिन् काले सूर्याचन्द्रमसौ. */
object AmavasyadanyatarasyamSutra : KrtAffixSutra(
    "3.1.122", "अमावस्यदन्यतरस्याम्",
    "अमा उपपद रहते वस् से काल-अधिकरण में ण्यत् होता है, और वृद्धि विकल्प से।",
    senses = setOf(DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("ण्यत्"),
) {
    override fun applies(it: KrtAsk) = it.root("वस्") && it.up("अमा")
    override fun readyForms(ask: KrtAsk) = listOf("अमावास्या", "अमावस्या")
}
