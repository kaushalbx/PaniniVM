package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.107 भुवो भावे: ब्रह्मभूयं गतः, देवभूयम्. */
object BhuvoBhaveSutra : KrtAffixSutra(
    "3.1.107", "भुवो भावे",
    "सुबन्त उपपद रहते उपसर्गरहित भू से भाव में क्यप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.root("भू") && !it.nic && it.upapada != null && it.pres.isEmpty()
}
