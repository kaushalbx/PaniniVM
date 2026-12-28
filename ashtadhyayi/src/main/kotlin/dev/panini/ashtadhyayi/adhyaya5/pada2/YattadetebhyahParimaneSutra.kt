package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 5.2.39 यत्तदेतेभ्यः परिमाणे वतुप्: यावत्, तावत्, एतावत्, with आ by 6.3.91. */
object YattadetebhyahParimaneSutra : TaddhitaAffixSutra(
    "5.2.39", "यत्तदेतेभ्यः परिमाणे वतुप्",
    "यद्, तद्, एतद् से वह इसका परिमाण है अर्थ में वतुप् होता है।",
    setOf(DerivationalMeaning.PARIMANA), listOf("वतुँप्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("यद्", "तद्", "एतद्")

    /** 6.3.91 आ सर्वनाम्नः: before वतुप् the last sound of the pronoun becomes आ. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) =
        state.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.AA), "6.3.91")
}
