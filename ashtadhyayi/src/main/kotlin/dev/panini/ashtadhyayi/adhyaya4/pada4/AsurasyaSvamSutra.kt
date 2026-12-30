package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.123 असुरस्य स्वम्: असुर्य. */
object AsurasyaSvamSutra : TaddhitaAffixSutra(
    "4.4.123", "असुरस्य स्वम्",
    "असुर से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("असुर") && state.says(DerivationalEnvironment.CHANDAS)
}
