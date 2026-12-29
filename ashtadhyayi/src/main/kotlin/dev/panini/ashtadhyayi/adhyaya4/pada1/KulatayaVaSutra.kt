package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.127 कुलटाया वा: कौलटिनेय, कौलटेय. */
object KulatayaVaSutra : TaddhitaAffixSutra(
    "4.1.127", "कुलटाया वा",
    "कुलटा से प्रकृत अर्थ में ढक् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढक्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुलटा")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "कुलटा" -> state.stemBecomes(stem, "कुलटिन")
        else -> state
    }
}
