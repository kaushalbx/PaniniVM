package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.109 संज्ञायाम्: शालभञ्जिका, तालभञ्जिका. */
object SamjnayamSutra : KrtAffixSutra(
    "3.3.109", "संज्ञायाम्",
    "संज्ञा में कर्म उपपद रहते स्त्रीलिङ्ग में ण्वुल् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("ण्वुल्"), bars = setOf("3.3.103"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.says(SAMJNA)
}
