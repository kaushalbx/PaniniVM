package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.35 शुष्कचूर्णरूक्षेषु पिषः: शुष्कपेषं पिनष्टि, चूर्णपेषम्, रूक्षपेषम्. */
object ShushkacurnarukshaSutra : KrtAffixSutra(
    "3.4.35", "शुष्कचूर्णरूक्षेषु पिषः",
    "शुष्क, चूर्ण, रूक्ष उपपद रहते पिष् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("पिष्") && it.up("शुष्क", "चूर्ण", "रूक्ष")
}
