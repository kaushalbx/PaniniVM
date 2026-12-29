package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.63 तत्र कुशलः पथः: पथक. */
object TatraKushalahPathahSutra : TaddhitaAffixSutra(
    "5.2.63", "तत्र कुशलः पथः",
    "पथिन् से उसमें कुशल के अर्थ में वुन् होता है।",
    setOf(DerivationalMeaning.KUSHALA), listOf("वुन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पथिन्")
}
