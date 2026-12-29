package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.129 अरण्यान्मनुष्ये: आरण्यक. */
object AranyanmanushyeSutra : TaddhitaAffixSutra(
    "4.2.129", "अरण्यान्मनुष्ये",
    "अरण्य से शैषिक अर्थ में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अरण्य") && state.says(DerivationalEnvironment.MANUSHYA)
}
