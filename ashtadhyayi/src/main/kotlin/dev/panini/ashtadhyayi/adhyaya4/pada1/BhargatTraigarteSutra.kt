package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.111 भर्गात् त्रैगर्ते: भार्गायण, भार्गि. */
object BhargatTraigarteSutra : TaddhitaAffixSutra(
    "4.1.111", "भर्गात् त्रैगर्ते",
    "भर्ग से सूत्र के अर्थ में फञ् होता है।",
    setOf(DerivationalMeaning.GOTRA), listOf("फञ्"), blocks = setOf("4.1.95", "4.1.92"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("भर्ग") && state.says(DerivationalEnvironment.GOTRA_VISHESHA)
}
