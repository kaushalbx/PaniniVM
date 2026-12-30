package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.116 दामन्यादित्रिगर्तषष्ठाच्छः: दामनीय, औलपीय, कौण्डोपरथीय, दाण्डकीय, क्रौष्टकीय, जालमानीय. */
object DamanyaditrigartashashthacchahSutra : TaddhitaAffixSutra(
    "5.3.116", "दामन्यादित्रिगर्तषष्ठाच्छः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में छ होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("छ"), blocks = setOf("5.3.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.AYUDHAJIVIN) && (stem.inGana(194) || stem.isIn("दामनि", "कौण्डोपरथ", "दाण्डकि", "क्रौष्टकि", "जालमानि", "ब्राह्मगुप्त", "जानकि"))
}
