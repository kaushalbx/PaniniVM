package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.27 अन्यथैवंकथमित्थंसु सिद्धाप्रयोगश्चेत्: अन्यथाकारं भुङ्क्ते, एवंकारम्, कथंकारम्, इत्थंकारम्. */
object AnyathaivamkathamSutra : KrtAffixSutra(
    "3.4.27", "अन्यथैवंकथमित्थंसु सिद्धाप्रयोगश्चेत्",
    "अन्यथा, एवम्, कथम्, इत्थम् उपपद रहते कृ से णमुल् होता है, यदि कृ का अपना अर्थ न हो।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("कृ") && it.up("अन्यथा", "एवम्", "कथम्", "इत्थम्")
}
