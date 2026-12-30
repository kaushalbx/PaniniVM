package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.138 कंशंभ्यां बभयुस्तितुतयसः: कम्ब, कम्भ, कंयु, कन्ति, कन्तु, कन्त. */
object KamshambhyamBabhayustitutayasahSutra : TaddhitaAffixSutra(
    "5.2.138", "कंशंभ्यां बभयुस्तितुतयसः",
    "कम्, शम् से सूत्र के अर्थ में ब और भ और युस् और ति और तु और त और यस् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("ब", "भ", "युस्", "ति", "तु", "त", "यस्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कम्", "शम्")
}
