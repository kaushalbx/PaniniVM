package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.112 रजःकृष्यासुतिपरिषदो वलच्: रजस्वल, कृषीवल, आसुतीवल, परिषद्वल (6.3.118 lengthens). By the vārttika also भ्रातृवल, पुत्रवल, उत्साहवल. */
object RajahkrshyasutiSutra : TaddhitaAffixSutra(
    "5.2.112", "रजःकृष्यासुतिपरिषदो वलच्",
    "रजस्, कृषि, आसुति, परिषद् से मत्वर्थ में वलच् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("वलच्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("रजस्", "कृषि", "आसुति", "परिषद्", "भ्रातृ", "पुत्र", "उत्साह")
}
