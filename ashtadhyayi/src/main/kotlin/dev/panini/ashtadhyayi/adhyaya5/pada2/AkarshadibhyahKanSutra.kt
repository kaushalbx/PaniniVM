package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.64 आकर्षादिभ्यः कन्: आकर्षक. */
object AkarshadibhyahKanSutra : TaddhitaAffixSutra(
    "5.2.64", "आकर्षादिभ्यः कन्",
    "आकर्ष आदि से उसमें कुशल के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.KUSHALA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(175)
}
