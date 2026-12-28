package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.185 पुवः संज्ञायाम्: पवित्र. */
object PuvahSamjnayamSutra : KrtAffixSutra(
    "3.2.185", "पुवः संज्ञायाम्",
    "संज्ञा में पू से करण में इत्र होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("इत्र"), bars = setOf("3.3.118"),
) {
    override fun applies(it: KrtAsk) = it.root("पू") && it.says(SAMJNA)
}
