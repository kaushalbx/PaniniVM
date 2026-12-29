package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.48 पूरणार्धाट्ठन्: द्वितीयिक, तृतीयिक, अर्धिक. */
object PuranardhatthanSutra : TaddhitaAffixSutra(
    "5.1.48", "पूरणार्धाट्ठन्",
    "द्वितीय, तृतीय, पञ्चम, सप्तम आदि से वह इसमें दिया जाता है के अर्थ में ठन् होता है।",
    setOf(DerivationalMeaning.ASMIN_DIYATE), listOf("ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्वितीय", "तृतीय", "पञ्चम", "सप्तम", "अर्ध")
}
