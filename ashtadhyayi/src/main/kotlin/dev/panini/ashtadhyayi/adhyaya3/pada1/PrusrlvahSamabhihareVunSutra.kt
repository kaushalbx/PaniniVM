package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.149 प्रुसृल्वः समभिहारे वुन्: प्रवकः, सरकः, लवकः. */
object PrusrlvahSamabhihareVunSutra : KrtAffixSutra(
    "3.1.149", "प्रुसृल्वः समभिहारे वुन्",
    "साधुकारी अर्थ में प्रु, सृ, लू से वुन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("वुन्"),
) {
    override fun applies(it: KrtAsk) = it.root("प्रु", "सृ", "लू") && it.says(DerivationalEnvironment.SADHUKARIN)
}
