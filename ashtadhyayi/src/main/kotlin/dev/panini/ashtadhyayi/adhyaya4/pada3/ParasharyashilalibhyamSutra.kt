package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.110 पाराशर्यशिलालिभ्यां भिक्षुनटसूत्रयोः: पाराशरिन्, शैलालिन्. */
object ParasharyashilalibhyamSutra : TaddhitaAffixSutra(
    "4.3.110", "पाराशर्यशिलालिभ्यां भिक्षुनटसूत्रयोः",
    "पाराशर्य, शिलालिन् से प्रकृत अर्थ में णिनिँ होता है।",
    setOf(DerivationalMeaning.PROKTA), listOf("णिनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पाराशर्य", "शिलालिन्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "पाराशर्य" -> state.stemBecomes(stem, "पाराशर")
        "शिलालिन्" -> state.stemBecomes(stem, "शैलाल्")
        else -> state
    }
}
