package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.116 पुष्यसिध्यौ नक्षत्रे: पुष्यः, सिध्यः; otherwise पोषणम्, सेधनम्. */
object PushyasidhyauNakshatreSutra : KrtAffixSutra(
    "3.1.116", "पुष्यसिध्यौ नक्षत्रे",
    "नक्षत्र अर्थ में पुष् और सिध् से अधिकरण में क्यप् होता है।",
    senses = setOf(DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.root("पुष्", "सिध्") && it.pres.isEmpty() && it.says(DerivationalEnvironment.NAKSHATRA)
}
