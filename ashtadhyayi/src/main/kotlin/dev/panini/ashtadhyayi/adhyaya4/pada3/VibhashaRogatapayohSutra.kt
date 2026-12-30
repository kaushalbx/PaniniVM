package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.13 विभाषा रोगातपयोः: शारदिक, शारद. */
object VibhashaRogatapayohSutra : TaddhitaAffixSutra(
    "4.3.13", "विभाषा रोगातपयोः",
    "शरद् से सूत्र के अर्थ में ठञ् विकल्प से होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), vibhasha = true, blocks = setOf("4.3.16", "4.2.114", "4.3.11"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शरद्") && state.says(DerivationalEnvironment.ROGA_ATAPA)
}
