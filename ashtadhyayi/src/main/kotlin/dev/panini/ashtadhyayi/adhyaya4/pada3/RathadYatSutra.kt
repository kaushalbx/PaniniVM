package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.121 रथाद्यत्: रथ्य, a wheel or a yoke; of a part of the chariot only. */
object RathadYatSutra : TaddhitaAffixSutra(
    "4.3.121", "रथाद्यत्",
    "रथ से उसके अङ्ग के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("यत्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = (stem.isIn("रथ") || stem.endsWith("रथ")) && state.says(DerivationalEnvironment.RATHANGA)
}
