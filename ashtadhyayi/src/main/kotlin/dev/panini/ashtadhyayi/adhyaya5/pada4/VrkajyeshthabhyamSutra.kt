package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.41 वृकज्येष्ठाभ्यां तिल्तातिलौ च छन्दसि: वृकति, ज्येष्ठताति. */
object VrkajyeshthabhyamSutra : TaddhitaAffixSutra(
    "5.4.41", "वृकज्येष्ठाभ्यां तिल्तातिलौ च छन्दसि",
    "वृक, ज्येष्ठ से सूत्र के अर्थ में तिल् होता है।",
    setOf(DerivationalMeaning.PRASHASTA), listOf("तिल्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वृक", "ज्येष्ठ") && state.says(DerivationalEnvironment.CHANDAS)

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when (stem.surface) { "ज्येष्ठ" -> "तातिल्"; else -> "तिल्" })
}
