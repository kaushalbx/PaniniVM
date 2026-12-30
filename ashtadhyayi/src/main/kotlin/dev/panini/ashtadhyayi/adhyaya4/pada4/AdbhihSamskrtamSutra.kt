package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.134 अद्भिः संस्कृतम्: अप्य. */
object AdbhihSamskrtamSutra : TaddhitaAffixSutra(
    "4.4.134", "अद्भिः संस्कृतम्",
    "अप् से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.SAMSKRTA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अप्") && state.says(DerivationalEnvironment.CHANDAS)
}
