package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.24 विंशतित्रिंशद्भ्यां ड्वुन्नसंज्ञायाम्: विंशक, त्रिंशक; as a name विंशतिक. */
object VimshatitrimshadbhyamDvunSutra : TaddhitaAffixSutra(
    "5.1.24", "विंशतित्रिंशद्भ्यां ड्वुन्नसंज्ञायाम्",
    "विंशति और त्रिंशत् से असंज्ञा में ड्वुन् होता है।",
    TaddhitaArtha.arhiya, listOf("ड्वुन्"), blocks = setOf("5.1.18", "5.1.19", "5.1.22"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("विंशति", "त्रिंशत्")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (state.says(DerivationalEnvironment.SAMJNA)) "कन्" else "ड्वुन्")
}
