package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.144 विभाषाऽमनुष्ये: पर्वतीय, पार्वत. */
object VibhashamanushyeSutra : TaddhitaAffixSutra(
    "4.2.144", "विभाषाऽमनुष्ये",
    "पर्वत से सूत्र के अर्थ में छ विकल्प से होता है।",
    TaddhitaArtha.shaishika, listOf("छ"), vibhasha = true, blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पर्वत") && state.says(DerivationalEnvironment.AMANUSHYA)
}
