package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.53 द्वितीयायां च: यष्टिग्राहं युध्यन्ते, लोष्टग्राहम्. */
object DvitiyayamCaNamulSutra : KrtAffixSutra(
    "3.4.53", "द्वितीयायां च",
    "शीघ्रता में द्वितीयान्त उपपद रहते धातु से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("ग्रह्") && !it.up("नामन्")
}
