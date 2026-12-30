package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.58 नाम्न्यादिशिग्रहोः: नामादेशमाचष्टे, नामग्राहमाचष्टे. */
object NamnyadishigrahohSutra : KrtAffixSutra(
    "3.4.58", "नाम्न्यादिशिग्रहोः",
    "नामन् उपपद रहते आ-दिश् और ग्रह् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.up("नामन्") && (it.root("ग्रह्") || it.root("दिश्") && it.pre == "आङ्")
}
