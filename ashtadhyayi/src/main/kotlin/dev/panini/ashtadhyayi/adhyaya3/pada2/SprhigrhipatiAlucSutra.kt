package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.2.158 स्पृहिगृहिपतिदयिनिद्रातन्द्राश्रद्धाभ्य आलुच्: दयालु, निद्रालु, श्रद्धालु.
 *
 * Vārttika: `AluciShinoGrahanamVartika`.
 */
object SprhigrhipatiAlucSutra : KrtAffixSutra(
    "3.2.158", "स्पृहिगृहिपतिदयिनिद्रातन्द्राश्रद्धाभ्य आलुच्",
    "स्पृह्, गृह्, पत्, दय्, निद्रा, तन्द्रा, श्रद्धा से शील अर्थ में आलुच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("आलुच्"), bars = setOf("3.2.152", "3.2.78"),
) {
    override fun applies(it: KrtAsk) = it.nic && it.root("स्पृह", "गृह", "पत", "स्पृह्", "गृह्") || it.root("दय्") || it.pre == "नि" && it.root("द्रा") || it.up("श्रत्") && it.root("धा")
}
