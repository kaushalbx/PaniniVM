package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.140 राज्ञः क च: राजकीय. The affix is that of 4.2.114; only the क् is new. */
object RajnahKaCaSutra : TaddhitaAffixSutra(
    "4.2.140", "राज्ञः क च",
    "राजन् को शैषिक अर्थों में ककारान्त आदेश और छ होता है।",
    TaddhitaArtha.shaishika, listOf("छ"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("राजन्")
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(dev.panini.shiksha.Vyanjana.KA), sutra)
}
