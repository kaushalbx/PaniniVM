package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.toVarnas

/** 4.1.97 सुधातुरकङ् च: सौधातकि; by the vārttika also वैयासकि, वारुडकि, नैषादकि, चाण्डालकि, बैम्बकि. */
object SudhaturAkanCaSutra : TaddhitaAffixSutra(
    "4.1.97", "सुधातुरकङ् च",
    "सुधातृ से अपत्य में इञ् और अन्त्य को अकङ् होता है; वार्तिक से व्यास आदि को भी।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("इञ्"), blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सुधातृ", "व्यास", "वरुड", "निषाद", "चण्डाल", "बिम्ब")
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.replaceTermVarnaRange(stem.id, stem.varnas.lastIndex, 1, "अक".toVarnas(), emptyMap(), sutra)
}
