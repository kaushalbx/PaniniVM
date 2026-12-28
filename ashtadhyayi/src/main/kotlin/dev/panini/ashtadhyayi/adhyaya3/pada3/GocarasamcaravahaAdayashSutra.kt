package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.119 गोचरसंचरवहव्रजव्यजापणनिगमाश्च: गोचर, सञ्चर, वह. */
object GocarasamcaravahaAdayashSutra : KrtAffixSutra(
    "3.3.119", "गोचरसंचरवहव्रजव्यजापणनिगमाश्च",
    "गोचर, संचर, वह, व्रज, व्यज, आपण, निगम घ-प्रत्ययान्त निपातन हैं।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("घ"), bars = setOf("3.3.121"),
) {
    override fun applies(it: KrtAsk) = it.says(SAMJNA) && (it.up("गो") && it.root("चर्") || it.pre == "सम्" && it.root("चर्") || it.pres.isEmpty() && it.root("वह्", "व्रज्") || it.pre == "वि" && it.root("अज्") || it.pre == "आङ्" && it.root("पण्") || it.pre == "नि" && it.root("गम्"))
}
