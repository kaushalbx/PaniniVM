package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.56 विशिपतिपदिस्कन्दां व्याप्यमानासेव्यमानयोः: गेहानुप्रवेशमास्ते, गेहानुप्रपातम्, गेहानुप्रपादम्, गेहावस्कन्दम्. */
object VishipatipadiskandamSutra : KrtAffixSutra(
    "3.4.56", "विशिपतिपदिस्कन्दां व्याप्यमानासेव्यमानयोः",
    "व्याप्ति या बार-बार में द्वितीयान्त उपपद रहते विश्, पत्, पद्, स्कन्द् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("विश्", "पत्", "पद्", "स्कन्द्")
}
