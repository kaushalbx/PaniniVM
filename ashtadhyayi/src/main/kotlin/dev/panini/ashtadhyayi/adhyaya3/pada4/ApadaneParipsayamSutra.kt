package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.52 अपादाने परीप्सायाम्: शय्योत्थायं धावति, रन्ध्रापकर्षं पयः पिबति. */
object ApadaneParipsayamSutra : KrtAffixSutra(
    "3.4.52", "अपादाने परीप्सायाम्",
    "शीघ्रता में अपादान उपपद रहते धातु से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.apadana
}
