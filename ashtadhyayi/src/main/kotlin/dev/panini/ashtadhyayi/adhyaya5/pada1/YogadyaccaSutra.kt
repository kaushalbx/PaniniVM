package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.102 योगाद्यच्च: योग्य, यौगिक. */
object YogadyaccaSutra : TaddhitaAffixSutra(
    "5.1.102", "योगाद्यच्च",
    "योग से उसके लिए समर्थ के अर्थ में यत् और ठञ् होता है।",
    setOf(DerivationalMeaning.TASMAI_PRABHAVATI), listOf("यत्", "ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("योग")
}
