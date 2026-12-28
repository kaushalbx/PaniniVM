package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.66 हव्येऽनन्तःपादम्: हव्यवाहन; inside a quarter of a verse हव्यवाह्. */
object HavyeAnantahpadamSutra : KrtAffixSutra(
    "3.2.66", "हव्येऽनन्तःपादम्",
    "छन्द में हव्य उपपद रहते, पाद के बीच न हो तो, वह् से ञ्युट् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ञ्युट्"), bars = setOf("3.2.64"),
) {
    override fun applies(it: KrtAsk) = it.up("हव्य") && it.says(CHANDAS) && !it.says(ANTAHPADA) && it.root("वह्")
}
