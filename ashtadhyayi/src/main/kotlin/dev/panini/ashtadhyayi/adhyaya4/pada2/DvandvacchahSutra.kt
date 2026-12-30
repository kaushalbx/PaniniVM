package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.6 द्वन्द्वाच्छः: राधानुराधीय, तिष्यपुनर्वसवीय. */
object DvandvacchahSutra : TaddhitaAffixSutra(
    "4.2.6", "द्वन्द्वाच्छः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में छ होता है।",
    setOf(DerivationalMeaning.NAKSHATRA_KALA), listOf("छ"), blocks = setOf("4.2.4"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.DVANDVA)
}
