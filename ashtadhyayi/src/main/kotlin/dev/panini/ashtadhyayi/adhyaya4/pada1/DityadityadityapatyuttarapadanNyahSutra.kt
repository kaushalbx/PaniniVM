package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.1.85 दित्यदित्यादित्यपत्युत्तरपदाण्ण्यः: दैत्य, आदित्य, प्राजापत्य; by its vārttika याम्य.
 *
 * Vārttikas: `BahishashTilopahVartika`, `LomnopatyeshuBahushuVartika`.
 */
object DityadityadityapatyuttarapadanNyahSutra : TaddhitaAffixSutra(
    "4.1.85", "दित्यदित्यादित्यपत्युत्तरपदाण्ण्यः",
    "दिति, अदिति, आदित्य और पति-अन्त से प्राग्दीव्यतीय अर्थों में ण्य होता है।",
    TaddhitaArtha.pragdivyatiya + setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ण्य"), blocks = setOf("4.1.92", "4.1.95", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दिति", "अदिति", "आदित्य", "यम") || stem.endsWith("पति") && !stem.inGana(53)
}
