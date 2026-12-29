package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.102 शिलाया ढः: शिलेय, curd firm as a stone. */
object ShilayaDhahSutra : TaddhitaAffixSutra(
    "5.3.102", "शिलाया ढः",
    "शिला से उसके समान के अर्थ में ढ होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("ढ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शिला")
}
