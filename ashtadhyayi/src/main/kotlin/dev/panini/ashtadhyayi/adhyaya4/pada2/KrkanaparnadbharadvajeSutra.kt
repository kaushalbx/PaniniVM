package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.145 कृकणपर्णाद्भारद्वाजे: कृकणीय, पर्णीय. */
object KrkanaparnadbharadvajeSutra : TaddhitaAffixSutra(
    "4.2.145", "कृकणपर्णाद्भारद्वाजे",
    "कृकण, पर्ण से शैषिक अर्थ में छ होता है।",
    TaddhitaArtha.shaishika, listOf("छ"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कृकण", "पर्ण")
}
