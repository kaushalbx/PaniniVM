package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.173 साल्वावयवप्रत्यग्रथकलकूटाश्मकादिञ्: औदुम्बरि, प्रात्यग्रथि, आश्मकि. */
object SalvavayavapratyagrathakalakutashmSutra : TaddhitaAffixSutra(
    "4.1.173", "साल्वावयवप्रत्यग्रथकलकूटाश्मकादिञ्",
    "उदुम्बर, तिलखल, मद्रकार, युगन्धर आदि से प्रकृत अर्थ में इञ् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("इञ्"), blocks = setOf("4.1.168", "4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.JANAPADA_KSHATRIYA) && stem.isIn("उदुम्बर", "तिलखल", "मद्रकार", "युगन्धर", "प्रत्यग्रथ", "कलकूट", "अश्मक")
}
