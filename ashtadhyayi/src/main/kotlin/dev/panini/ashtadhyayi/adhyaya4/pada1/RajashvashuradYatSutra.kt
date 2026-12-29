package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.137 राजश्वशुराद्यत्: राजन्य, of the class (vārttika); श्वशुर्य. */
object RajashvashuradYatSutra : TaddhitaAffixSutra(
    "4.1.137", "राजश्वशुराद्यत्",
    "राजन् (जाति) और श्वशुर से अपत्य में यत् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("यत्"), blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("श्वशुर") || stem.isIn("राजन्") && state.says(DerivationalEnvironment.JATI)
}
