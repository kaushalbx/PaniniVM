package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.17 प्रावृष एण्यः: प्रावृषेण्य; what is born then is प्रावृषिक (4.3.26). */
object PravrshaEnyahSutra : TaddhitaAffixSutra(
    "4.3.17", "प्रावृष एण्यः",
    "प्रावृष् से शैषिक अर्थों में एण्य होता है।",
    TaddhitaArtha.shaishika, listOf("एण्य"), blocks = setOf("4.2.114", "4.3.16", "4.3.11"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("प्रावृष्")
}
