package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.30 यावति विन्दजीवोः: यावद्वेदं भुङ्क्ते, यावज्जीवमधीते. */
object YavatiVindajivohSutra : KrtAffixSutra(
    "3.4.30", "यावति विन्दजीवोः",
    "यावत् उपपद रहते विन्द् और जीव् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.up("यावत्") && (it.id == "06.0168" || it.root("जीव्"))
}
