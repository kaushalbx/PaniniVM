package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.111 ई च खनः: खेयम्. */
object IiCaKhanahSutra : KrtAffixSutra(
    "3.1.111", "ई च खनः",
    "खन् से क्यप् होता है और अन्त्य को ई।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.root("खन्") && !it.nic
    override fun rootForm(ask: KrtAsk) = "खे"
}
