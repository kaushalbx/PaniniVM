package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.119 क्षुद्राभ्रमरवटरपादपादञ्: क्षौद्र, भ्रामर, वाटर, पादप. */
object KshudrabhramaravatarapadapadanSutra : TaddhitaAffixSutra(
    "4.3.119", "क्षुद्राभ्रमरवटरपादपादञ्",
    "क्षुद्रा, भ्रमर, वटर, पादप से उससे कृत वस्तु की संज्ञा के अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.KRTA_SAMJNA), listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("क्षुद्रा", "भ्रमर", "वटर", "पादप")
}
