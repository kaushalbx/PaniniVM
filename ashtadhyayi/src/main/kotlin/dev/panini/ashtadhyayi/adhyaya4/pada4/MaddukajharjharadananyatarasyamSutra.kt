package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.56 मड्डुकझर्झरादणन्यतरस्याम्: माड्डुक, माड्डुकिक, झार्झर, झार्झरिक. */
object MaddukajharjharadananyatarasyamSutra : TaddhitaAffixSutra(
    "4.4.56", "मड्डुकझर्झरादणन्यतरस्याम्",
    "मड्डुक, झर्झर से प्रकृत अर्थ में अण् विकल्प से होता है।",
    setOf(DerivationalMeaning.SHILPA), listOf("अण्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मड्डुक", "झर्झर")
}
