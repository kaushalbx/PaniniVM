package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.97 नद्यादिभ्यो ढक्: नादेय, माहेय, वाराणसेय. */
object NadyadibhyoDhakSutra : TaddhitaAffixSutra(
    "4.2.97", "नद्यादिभ्यो ढक्",
    "नद्यादि से शैषिक अर्थों में ढक् होता है।",
    TaddhitaArtha.shaishika, listOf("ढक्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(106)
}
