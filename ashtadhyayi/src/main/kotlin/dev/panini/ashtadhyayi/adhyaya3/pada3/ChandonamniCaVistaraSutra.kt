package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.34 छन्दोनाम्नि च: विष्टार, with ष् by 8.3.94. */
object ChandonamniCaVistaraSutra : KrtAffixSutra(
    "3.3.34", "छन्दोनाम्नि च",
    "छन्द के नाम में वि-पूर्वक स्तॄ से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.33"),
) {
    override fun applies(it: KrtAsk) = it.pre == "वि" && it.root("स्तॄ", "स्तृ") && it.says(CHANDONAMA)
}
