package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.117 पर्श्वादियौधेयादिभ्यामणञौ: पार्शव, आसुर, यौधेय, भारत. */
object ParshvadiyaudheyadibhyamananauSutra : TaddhitaAffixSutra(
    "5.3.117", "पर्श्वादियौधेयादिभ्यामणञौ",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("अण्"), blocks = setOf("5.3.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.AYUDHAJIVIN) && (stem.inGana(195) || stem.inGana(196))

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.inGana(195)) "अण्" else "अञ्")
}
