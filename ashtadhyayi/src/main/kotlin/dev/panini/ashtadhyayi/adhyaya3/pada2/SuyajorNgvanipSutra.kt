package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.103 सुयजोर्ङ्वनिप्: सुत्वन्, यज्वन्. */
object SuyajorNgvanipSutra : KrtAffixSutra(
    "3.2.103", "सुयजोर्ङ्वनिप्",
    "भूत में सु और यज् से ङ्वनिप् होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("ङ्वनिँप्"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.root("सु", "यज्")
}
