package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.49 भागाद्यच्च: भाग्य, भागिक. */
object BhagadyaccaSutra : TaddhitaAffixSutra(
    "5.1.49", "भागाद्यच्च",
    "भाग से वह इसमें दिया जाता है के अर्थ में यत् और ठन् होता है।",
    setOf(DerivationalMeaning.ASMIN_DIYATE), listOf("यत्", "ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("भाग")
}
