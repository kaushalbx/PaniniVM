package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.110: चौड, श्राद्ध. */
object CudadibhyaVartika : TaddhitaAffixSutra(
    "vartika:5.1.110:cudadibhyah", "चूडादिभ्य उपसंख्यानम्",
    "चूडा आदि से प्रयोजन अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.PRAYOJANA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("चूडा", "श्रद्धा")
}
