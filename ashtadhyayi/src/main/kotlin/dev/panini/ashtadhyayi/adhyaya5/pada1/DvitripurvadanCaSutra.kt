package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.36 द्वित्रिपूर्वादण् च: द्वैशाण, द्विशाण्य, द्विशाण. */
object DvitripurvadanCaSutra : TaddhitaAffixSutra(
    "5.1.36", "द्वित्रिपूर्वादण् च",
    "द्विशाण, त्रिशाण से सूत्र के अर्थ में अण् विकल्प से होता है।",
    TaddhitaArtha.arhiya, listOf("अण्"), vibhasha = true, blocks = setOf("5.1.35"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्विशाण", "त्रिशाण")
}
