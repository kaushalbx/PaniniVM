package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 5.2.40 किमिदम्भ्यां वो घः: कियत्, इयत्: the व् of वतुप् becomes घ्, which 7.1.2 makes इय्. */
object KimidambhyamVoGhahSutra : TaddhitaAffixSutra(
    "5.2.40", "किमिदम्भ्यां वो घः",
    "किम्, इदम् से परिमाण अर्थ में वतुप् होता है और उसके व को घ।",
    setOf(DerivationalMeaning.PARIMANA), listOf("वतुँप्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("किम्", "इदम्")

    /** 6.3.90 इदंकिमोरीश्की gives ई and की before वतुप्; the घ् is this sūtra's own. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = forKiyat(state, stem, affix)

    /** 5.2.41 takes over the same वतुप्. */
    internal fun forKiyat(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) =
        state.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, (if (stem.isIn("किम्")) "की" else "ई").toVarnas(), emptyMap(), "6.3.90")
            .replaceTermVarna(affix.id, 0, listOf(Vyanjana.GHA), sutra)
}
