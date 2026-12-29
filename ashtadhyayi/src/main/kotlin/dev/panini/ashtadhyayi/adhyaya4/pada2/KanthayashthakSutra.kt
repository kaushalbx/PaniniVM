package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.102 कन्थायाष्ठक्: कान्थिक. */
object KanthayashthakSutra : TaddhitaAffixSutra(
    "4.2.102", "कन्थायाष्ठक्",
    "कन्था से शैषिक अर्थ में ठक् होता है।",
    TaddhitaArtha.shaishika, listOf("ठक्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कन्था")
}
