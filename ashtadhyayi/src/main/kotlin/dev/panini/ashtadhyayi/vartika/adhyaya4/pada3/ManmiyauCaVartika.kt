package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.60: माध्यम, मध्यमीय. */
object ManmiyauCaVartika : TaddhitaAffixSutra(
    "vartika:4.3.60:man-miyau-ca", "मण्मीयौ च प्रत्ययौ वक्तव्यौ",
    "मध्य से तत्र भव अर्थ में मण् और मीय होते हैं।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("मण्", "मीय"), vibhasha = true, blocks = setOf("4.2.114", "4.3.8"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मध्य") && !state.says(DerivationalEnvironment.SAMPRATIKA)
}
