package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.133 ढकि लोपः: पैतृष्वसेय. That a ढक् follows is known from this sūtra itself. */
object DhakiLopahSutra : TaddhitaAffixSutra(
    "4.1.133", "ढकि लोपः",
    "पितृष्वसृ से ढक् भी होता है और उसके अन्त्य का लोप।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढक्"), vibhasha = true, blocks = setOf("4.1.132"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पितृष्वसृ")
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.deleteTermVarnas(stem.id, stem.varnas.lastIndex, 1, sutra)
}
