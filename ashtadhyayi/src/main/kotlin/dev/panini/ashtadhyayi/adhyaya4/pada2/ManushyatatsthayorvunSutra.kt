package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.134 मनुष्यतत्स्थयोर्वुञ्: काच्छक, सैन्धवक. */
object ManushyatatsthayorvunSutra : TaddhitaAffixSutra(
    "4.2.134", "मनुष्यतत्स्थयोर्वुञ्",
    "कच्छ, सिन्धु, वर्णु, गन्धार आदि से शैषिक अर्थ में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.3.32", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कच्छ", "सिन्धु", "वर्णु", "गन्धार", "मधुमत्", "कम्बोज", "कश्मीर", "साल्व") && state.says(DerivationalEnvironment.MANUSHYA)
}
