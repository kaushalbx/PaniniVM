package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.120 दूतस्य भागकर्मणी: दूत्य. */
object DutasyaBhagakarmaniSutra : TaddhitaAffixSutra(
    "4.4.120", "दूतस्य भागकर्मणी",
    "दूत से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.BHAGA_KARMAN), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दूत") && state.says(DerivationalEnvironment.CHANDAS)
}
