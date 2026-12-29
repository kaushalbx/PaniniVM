package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.20 क्षीराड्ढञ्: क्षैरेय. */
object KshiraddhanSutra : TaddhitaAffixSutra(
    "4.2.20", "क्षीराड्ढञ्",
    "क्षीर से प्रकृत अर्थ में ढञ् होता है।",
    setOf(DerivationalMeaning.SAMSKRTA_BHAKSHA), listOf("ढञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("क्षीर")
}
