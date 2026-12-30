package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.116 अग्राद्यत्: अग्र्य, अग्रिय, अग्रीय. */
object AgradyatSutra : TaddhitaAffixSutra(
    "4.4.116", "अग्राद्यत्",
    "अग्र से सूत्र के अर्थ में यत् विकल्प से होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("यत्"), vibhasha = true, blocks = setOf("4.4.117", "4.4.110", "4.3.23"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अग्र") && state.says(DerivationalEnvironment.CHANDAS)
}
