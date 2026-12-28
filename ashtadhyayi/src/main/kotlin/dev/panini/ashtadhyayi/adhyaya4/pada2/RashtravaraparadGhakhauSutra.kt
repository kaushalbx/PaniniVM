package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.93 राष्ट्रावारपाराद् घखौ: राष्ट्रिय, अवारपारीण. */
object RashtravaraparadGhakhauSutra : TaddhitaAffixSutra(
    "4.2.93", "राष्ट्रावारपाराद् घखौ",
    "राष्ट्र से घ और अवारपार से ख शैषिक अर्थों में होते हैं।",
    TaddhitaArtha.shaishika, listOf("घ"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("राष्ट्र", "अवारपार", "अवार", "पार", "पारावार")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("राष्ट्र")) "घ" else "ख")
}
