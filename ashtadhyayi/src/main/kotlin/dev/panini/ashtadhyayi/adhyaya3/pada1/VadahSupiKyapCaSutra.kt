package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.106 वदः सुपि क्यप् च: ब्रह्मोद्यम्, ब्रह्मवद्यम्; but वाद्यम्, प्रवाद्यम्. */
object VadahSupiKyapCaSutra : KrtAffixSutra(
    "3.1.106", "वदः सुपि क्यप् च",
    "सुबन्त उपपद रहते उपसर्गरहित वद् से क्यप् और यत् होते हैं।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्", "यत्"),
) {
    override fun applies(it: KrtAsk) = it.root("वद्") && !it.nic && it.upapada != null && it.pres.isEmpty() && !it.up("नञ्")
}
