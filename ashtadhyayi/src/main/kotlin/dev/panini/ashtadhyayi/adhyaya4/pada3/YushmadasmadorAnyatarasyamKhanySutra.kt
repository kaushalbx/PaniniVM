package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.1 युष्मदस्मदोरन्यतरस्यां खञ् च: यौष्माकीण, युष्मदीय, यौष्माक. */
object YushmadasmadorAnyatarasyamKhanySutra : TaddhitaAffixSutra(
    "4.3.1", "युष्मदस्मदोरन्यतरस्यां खञ् च",
    "युष्मद्, अस्मद् से खञ्, छ और अण् शैषिक अर्थों में होते हैं।",
    TaddhitaArtha.shaishika, listOf("खञ्", "छ", "अण्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("युष्मद्", "अस्मद्")
}
