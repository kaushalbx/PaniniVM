package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.118 प्रत्यपिभ्यां ग्रहेः: मत्तस्य न प्रतिगृह्यम्, नापिगृह्यम्; in ordinary speech प्रतिग्राह्यम्. */
object PratyapibhyamGrahehSutra : KrtAffixSutra(
    "3.1.118", "प्रत्यपिभ्यां ग्रहेः",
    "वेद में प्रति और अपि से परे ग्रह् से क्यप् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.root("ग्रह्") && !it.nic && it.pre in setOf("प्रति", "अपि") && it.says(DerivationalEnvironment.CHANDAS)
}
