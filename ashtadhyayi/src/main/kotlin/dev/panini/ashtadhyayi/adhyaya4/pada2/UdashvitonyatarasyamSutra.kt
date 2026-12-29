package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.19 उदश्वितोऽन्यतरस्याम्: औदश्वित्क, औदश्वित. */
object UdashvitonyatarasyamSutra : TaddhitaAffixSutra(
    "4.2.19", "उदश्वितोऽन्यतरस्याम्",
    "उदश्वित् से प्रकृत अर्थ में ठक् विकल्प से होता है।",
    setOf(DerivationalMeaning.SAMSKRTA_BHAKSHA), listOf("ठक्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उदश्वित्")
}
