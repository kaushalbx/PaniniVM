package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.59 संख्यायाश्च गुणान्तायाः: द्विगुणा, त्रिगुणा. */
object SamkhyayashcaGunantayahSutra : TaddhitaAffixSutra(
    "5.4.59", "संख्यायाश्च गुणान्तायाः",
    "द्विगुण, त्रिगुण, चतुर्गुण, पञ्चगुण से सूत्र के अर्थ में डाच् होता है।",
    setOf(DerivationalMeaning.KRNO_YOGA), listOf("डाच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्विगुण", "त्रिगुण", "चतुर्गुण", "पञ्चगुण")
}
