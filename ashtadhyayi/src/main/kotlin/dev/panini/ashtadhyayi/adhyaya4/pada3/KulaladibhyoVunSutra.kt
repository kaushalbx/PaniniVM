package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.118 कुलालादिभ्यो वुञ्: कौलालक, वारुडक. */
object KulaladibhyoVunSutra : TaddhitaAffixSutra(
    "4.3.118", "कुलालादिभ्यो वुञ्",
    "कुलाल, वरुड, चण्डाल, निषाद आदि से उससे कृत वस्तु की संज्ञा के अर्थ में वुञ् होता है।",
    setOf(DerivationalMeaning.KRTA_SAMJNA), listOf("वुञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुलाल", "वरुड", "चण्डाल", "निषाद", "कर्मार")
}
