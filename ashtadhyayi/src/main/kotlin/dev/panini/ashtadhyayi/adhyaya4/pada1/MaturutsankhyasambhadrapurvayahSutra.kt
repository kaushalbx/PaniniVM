package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.115 मातुरुत्सङ्ख्यासम्भद्रपूर्वायाः: द्वैमातुर, षाण्मातुर, भाद्रमातुर. */
object MaturutsankhyasambhadrapurvayahSutra : TaddhitaAffixSutra(
    "4.1.115", "मातुरुत्सङ्ख्यासम्भद्रपूर्वायाः",
    "द्विमातृ, षण्मातृ, सम्मातृ, भद्रमातृ से प्रकृत अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्विमातृ", "षण्मातृ", "सम्मातृ", "भद्रमातृ")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "द्विमातृ" -> state.stemBecomes(stem, "द्विमातुर्")
        "षण्मातृ" -> state.stemBecomes(stem, "षण्मातुर्")
        "सम्मातृ" -> state.stemBecomes(stem, "सम्मातुर्")
        "भद्रमातृ" -> state.stemBecomes(stem, "भद्रमातुर्")
        else -> state
    }
}
