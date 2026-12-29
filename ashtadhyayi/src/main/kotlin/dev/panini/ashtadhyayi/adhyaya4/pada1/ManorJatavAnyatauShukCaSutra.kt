package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.toVarnas

/** 4.1.161 मनोर्जातावञ्यतौ षुक् च: मानुष, मनुष्य, of the class; a child of Manu is मानव. */
object ManorJatavAnyatauShukCaSutra : TaddhitaAffixSutra(
    "4.1.161", "मनोर्जातावञ्यतौ षुक् च",
    "मनु से जाति में अञ् और यत् होते हैं, और षुक् आगम।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("यत्", "अञ्"), blocks = setOf("4.1.105"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मनु") && state.says(DerivationalEnvironment.JATI)
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.replaceTermVarnaRange(stem.id, stem.varnas.lastIndex, 1, "उष्".toVarnas(), mapOf(0 to 0), sutra)
}
