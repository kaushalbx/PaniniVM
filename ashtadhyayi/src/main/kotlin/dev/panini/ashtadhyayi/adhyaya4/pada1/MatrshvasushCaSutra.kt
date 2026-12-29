package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.134 मातृष्वसुश्च: मातृष्वस्रीय, मातृष्वसेय. */
object MatrshvasushCaSutra : TaddhitaAffixSutra(
    "4.1.134", "मातृष्वसुश्च",
    "मातृष्वसृ को पितृष्वसृ के समान छण्, और ढक् के साथ अन्त्य-लोप होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("छण्", "ढक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मातृष्वसृ")
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = if (affix.upadesha == "ढक्") state.deleteTermVarnas(stem.id, stem.varnas.lastIndex, 1, sutra) else state
}
