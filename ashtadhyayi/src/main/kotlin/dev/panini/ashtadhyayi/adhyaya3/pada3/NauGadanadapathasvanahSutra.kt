package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.64 नौ गदनदपठस्वनः: निगाद, निनाद, निपाठ. */
object NauGadanadapathasvanahSutra : KrtAffixSutra(
    "3.3.64", "नौ गदनदपठस्वनः",
    "नि-पूर्वक गद्, नद्, पठ्, स्वन् से विकल्प से अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.pre == "नि" && it.root("गद्", "नद्", "पठ्", "स्वन्")
}
