package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.153 सूददीपदीक्षश्च: युच् does not come, so तृन् stays: सूदितृ, दीपितृ beside दीप्र (3.2.167), दीक्षितृ. */
object SudadipadikshashCaSutra : KrtAffixSutra(
    "3.2.153", "सूददीपदीक्षश्च",
    "सूद्, दीप्, दीक्ष् से युच् नहीं होता, तृन् ही होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("तृन्"), bars = setOf("3.2.149"),
) {
    override fun applies(it: KrtAsk) = it.root("सूद्", "दीप्", "दीक्ष्")
}
