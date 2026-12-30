package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.5 सर्वचर्मणः कृतः खखञौ: सर्वचर्मीण, सार्वचर्मीण. */
object SarvacarmanahKrtahSutra : TaddhitaAffixSutra(
    "5.2.5", "सर्वचर्मणः कृतः खखञौ",
    "सर्वचर्मन् से सूत्र के अर्थ में ख और खञ् होता है।",
    setOf(DerivationalMeaning.TENA_KRTA), listOf("ख", "खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सर्वचर्मन्")
}
