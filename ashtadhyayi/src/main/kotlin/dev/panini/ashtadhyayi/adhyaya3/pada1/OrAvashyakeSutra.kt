package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.125 ओरावश्यके: लाव्यम्, पाव्यम्; otherwise लव्यम्. */
object OrAvashyakeSutra : KrtAffixSutra(
    "3.1.125", "ओरावश्यके",
    "आवश्यक अर्थ में उवर्णान्त धातु से ण्यत् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("ण्यत्"),
) {
    override fun applies(it: KrtAsk) = it.endsInU && it.says(DerivationalEnvironment.AVASHYAKA)
}
