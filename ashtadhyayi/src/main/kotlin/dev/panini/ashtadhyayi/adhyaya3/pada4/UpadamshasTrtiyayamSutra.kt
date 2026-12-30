package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.47 उपदंशस्तृतीयायाम्: मूलकोपदंशं भुङ्क्ते, or मूलकेनोपदंशम् by 2.2.21. */
object UpadamshasTrtiyayamSutra : KrtAffixSutra(
    "3.4.47", "उपदंशस्तृतीयायाम्",
    "तृतीयान्त उपपद रहते उप-दंश् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karana && it.root("दंश्") && it.pre == "उप"
}
