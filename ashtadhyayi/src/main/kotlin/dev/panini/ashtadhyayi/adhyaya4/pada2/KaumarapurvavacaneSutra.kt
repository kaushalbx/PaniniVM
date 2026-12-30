package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.13 कौमारापूर्ववचने: कौमार. */
object KaumarapurvavacaneSutra : TaddhitaAffixSutra(
    "4.2.13", "कौमारापूर्ववचने",
    "कुमारी से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.APURVA_VACANA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुमारी")
}
