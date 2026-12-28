package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.140 त्रसिगृधिधृषिक्षिपेः क्नुः: त्रस्नु, गृध्नु, धृष्णु. */
object TrasigrdhidhrshikshipehKnuhSutra : KrtAffixSutra(
    "3.2.140", "त्रसिगृधिधृषिक्षिपेः क्नुः",
    "त्रस्, गृध्, धृष्, क्षिप् से शील अर्थ में क्नु होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("क्नु"),
) {
    override fun applies(it: KrtAsk) = it.root("त्रस्", "गृध्", "धृष्", "क्षिप्") && it.upapada == null && it.pres.isEmpty()
}
