package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.9 अ साम्प्रतिके: मध्य. */
object ASampratikeSutra : TaddhitaAffixSutra(
    "4.3.9", "अ साम्प्रतिके",
    "मध्य से सूत्र के अर्थ में अ होता है।",
    TaddhitaArtha.shaishika, listOf("अ"), blocks = setOf("4.3.8", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मध्य") && state.says(DerivationalEnvironment.SAMPRATIKA)
}
