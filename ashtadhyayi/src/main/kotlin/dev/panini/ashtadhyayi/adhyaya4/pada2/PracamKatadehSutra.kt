package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.139 प्राचां कटादेः: कटनगरीय, कटघोषीय. */
object PracamKatadehSutra : TaddhitaAffixSutra(
    "4.2.139", "प्राचां कटादेः",
    "कटनगर, कटघोष, कटपल्वल से शैषिक अर्थ में छ होता है।",
    TaddhitaArtha.shaishika, listOf("छ"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कटनगर", "कटघोष", "कटपल्वल")
}
