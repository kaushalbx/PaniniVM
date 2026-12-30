package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.143 पर्वताच्च: पर्वतीय. */
object ParvataccaSutra : TaddhitaAffixSutra(
    "4.2.143", "पर्वताच्च",
    "पर्वत से शैषिक अर्थ में छ होता है।",
    TaddhitaArtha.shaishika, listOf("छ"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पर्वत") && !state.says(DerivationalEnvironment.AMANUSHYA)
}
