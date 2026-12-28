package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.53 अमनुष्यकर्तृके च: श्लेष्मघ्न, पित्तघ्न. */
object AmanushyakartrkeCaSutra : KrtAffixSutra(
    "3.2.53", "अमनुष्यकर्तृके च",
    "मनुष्य से भिन्न कर्ता में हन् से टक् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("टक्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("हन्") && it.says(AMANUSHYA_KARTR)
}
