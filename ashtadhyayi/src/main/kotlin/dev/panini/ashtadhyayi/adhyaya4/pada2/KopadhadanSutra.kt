package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.132 कोपधादण्: आर्षिक, माहिषिक. */
object KopadhadanSutra : TaddhitaAffixSutra(
    "4.2.132", "कोपधादण्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    TaddhitaArtha.shaishika, listOf("अण्"), blocks = setOf("4.2.124", "4.2.125", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isKopadha() && (state.says(DerivationalEnvironment.JANAPADA_DESHA) || state.says(DerivationalEnvironment.DESHA))
}
