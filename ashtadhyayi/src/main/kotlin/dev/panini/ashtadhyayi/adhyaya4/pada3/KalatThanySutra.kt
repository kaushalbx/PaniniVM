package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.11 कालाट्ठञ्: मासिक, सांवत्सरिक. */
object KalatThanySutra : TaddhitaAffixSutra(
    "4.3.11", "कालाट्ठञ्",
    "कालवाची से शैषिक अर्थों में ठञ् होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), blocks = setOf("4.3.73", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.KALA_VACANA)
}
