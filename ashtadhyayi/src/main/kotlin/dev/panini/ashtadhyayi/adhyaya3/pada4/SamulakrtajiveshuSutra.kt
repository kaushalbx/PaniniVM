package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.36 समूलाकृतजीवेषु हन्कृञ्ग्रहः: समूलघातं हन्ति, अकृतकारं करोति, जीवग्राहं गृह्णाति. */
object SamulakrtajiveshuSutra : KrtAffixSutra(
    "3.4.36", "समूलाकृतजीवेषु हन्कृञ्ग्रहः",
    "समूल, अकृत, जीव उपपद रहते क्रमशः हन्, कृ, ग्रह् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.up("समूल") && it.root("हन्") || it.up("अकृत") && it.root("कृ") || it.up("जीव") && it.root("ग्रह्")
}
