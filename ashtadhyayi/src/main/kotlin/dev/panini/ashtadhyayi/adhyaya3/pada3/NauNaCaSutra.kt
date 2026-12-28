package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.60 नौ ण च: निघस. */
object NauNaCaSutra : KrtAffixSutra(
    "3.3.60", "नौ ण च",
    "नि-पूर्वक अद् से ण और अप् होते हैं।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("ण", "अप्"), bars = setOf("3.3.59"),
) {
    override fun applies(it: KrtAsk) = it.pre == "नि" && it.root("अद्")
}
