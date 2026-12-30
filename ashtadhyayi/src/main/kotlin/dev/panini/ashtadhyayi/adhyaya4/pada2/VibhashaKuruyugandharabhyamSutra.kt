package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.130 विभाषा कुरुयुगन्धराभ्याम्: कौरवक, कौरव, यौगन्धरक, यौगन्धर. */
object VibhashaKuruyugandharabhyamSutra : TaddhitaAffixSutra(
    "4.2.130", "विभाषा कुरुयुगन्धराभ्याम्",
    "कुरु, युगन्धर से शैषिक अर्थ में वुञ् विकल्प से होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), vibhasha = true, blocks = setOf("4.2.133", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुरु", "युगन्धर")
}
