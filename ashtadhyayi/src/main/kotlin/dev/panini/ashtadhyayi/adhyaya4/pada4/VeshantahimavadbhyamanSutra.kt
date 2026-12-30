package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.112 वेशन्तहिमवद्भ्यामण्: वैशन्त, हैमवत. */
object VeshantahimavadbhyamanSutra : TaddhitaAffixSutra(
    "4.4.112", "वेशन्तहिमवद्भ्यामण्",
    "वेशन्त, हिमवत् से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("अण्"), blocks = setOf("4.4.110"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वेशन्त", "हिमवत्") && state.says(DerivationalEnvironment.CHANDAS)
}
