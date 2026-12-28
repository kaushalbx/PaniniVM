package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.104 अव्ययात्त्यप्: अमात्य, इहत्य, तत्रत्य, इतस्त्य: the vārttika counts out these. */
object AvyayatTyapSutra : TaddhitaAffixSutra(
    "4.2.104", "अव्ययात्त्यप्",
    "अमा, इह, क्व, तसन्त, त्रल्-अन्त अव्ययों से शैषिक अर्थों में त्यप् होता है।",
    TaddhitaArtha.shaishika, listOf("त्यप्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अमा", "इह", "क्व", "इतस्", "ततस्", "यतस्", "कुतस्", "तत्र", "यत्र", "अत्र", "कुत्र")
}
