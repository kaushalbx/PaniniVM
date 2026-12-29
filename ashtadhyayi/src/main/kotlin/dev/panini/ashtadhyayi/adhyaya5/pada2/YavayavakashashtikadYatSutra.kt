package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.3 यवयवकषष्टिकाद्यत्: यव्य, यवक्य, षष्टिक्य. */
object YavayavakashashtikadYatSutra : TaddhitaAffixSutra(
    "5.2.3", "यवयवकषष्टिकाद्यत्",
    "यव, यवक, षष्टिक से क्षेत्र अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.BHAVANA_KSHETRA), listOf("यत्"), blocks = setOf("5.2.1"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("यव", "यवक", "षष्टिक")
}
