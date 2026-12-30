package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.62 त्रिंशच्चत्वारिंशतोर्ब्राह्मणे संज्ञायां डण्: त्रैंश, चात्वारिंश. */
object TrimshaccatvarimshatorbrahmaneSutra : TaddhitaAffixSutra(
    "5.1.62", "त्रिंशच्चत्वारिंशतोर्ब्राह्मणे संज्ञायां डण्",
    "त्रिंशत्, चत्वारिंशत् से सूत्र के अर्थ में डण् होता है।",
    setOf(DerivationalMeaning.ASYA_PARIMANA), listOf("डण्"), blocks = setOf("5.1.22"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("त्रिंशत्", "चत्वारिंशत्") && state.says(DerivationalEnvironment.BRAHMANA_GRANTHA)
}
