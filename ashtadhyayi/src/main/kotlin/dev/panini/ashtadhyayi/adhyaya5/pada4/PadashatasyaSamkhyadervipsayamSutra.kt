package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.1 पादशतस्य संख्यादेर्वीप्सायां वुन् लोपश्च: द्विपदिका, द्विशतिका. */
object PadashatasyaSamkhyadervipsayamSutra : TaddhitaAffixSutra(
    "5.4.1", "पादशतस्य संख्यादेर्वीप्सायां वुन् लोपश्च",
    "द्विपाद, त्रिपाद, द्विशत, त्रिशत से सूत्र के अर्थ में वुन् होता है।",
    setOf(DerivationalMeaning.VIPSA), listOf("वुन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्विपाद", "त्रिपाद", "द्विशत", "त्रिशत")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "द्विपाद" -> state.stemBecomes(stem, "द्विपद्")
        "त्रिपाद" -> state.stemBecomes(stem, "त्रिपद्")
        "द्विशत" -> state.stemBecomes(stem, "द्विशत्")
        "त्रिशत" -> state.stemBecomes(stem, "त्रिशत्")
        else -> state
    }

    override val feminine get() = true
}
