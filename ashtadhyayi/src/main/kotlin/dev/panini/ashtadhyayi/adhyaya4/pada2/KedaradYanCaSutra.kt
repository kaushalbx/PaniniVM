package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.40 केदाराद्यञ्च: कैदार्य, कैदारक; by the vārttika गाणिक्य. */
object KedaradYanCaSutra : TaddhitaAffixSutra(
    "4.2.40", "केदाराद्यञ्च",
    "केदार से समूह में यञ् और वुञ् होते हैं; वार्तिक से गणिका से यञ्।",
    setOf(DerivationalMeaning.SAMUHA), listOf("यञ्", "वुञ्"), blocks = setOf("4.2.47"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("केदार", "गणिका")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = if (stem.isIn("केदार")) listOf("यञ्", "वुञ्") else listOf("यञ्")
}
