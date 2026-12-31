package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.23: अन्तिम. */
object AntacCaVartika : TaddhitaAffixSutra(
    "vartika:4.3.23:antac-ca", "अन्ताच्चेति वक्तव्यम्",
    "अन्त से शैषिक अर्थ में डिमच् होता है।",
    TaddhitaArtha.shaishika, listOf("डिमच्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अन्त")
}
