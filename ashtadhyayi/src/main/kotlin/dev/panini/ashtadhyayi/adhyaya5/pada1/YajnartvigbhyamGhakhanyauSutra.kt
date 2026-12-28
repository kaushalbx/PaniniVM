package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.71 यज्ञर्त्विग्भ्यां घखञौ: यज्ञिय, आर्त्विजीन. */
object YajnartvigbhyamGhakhanyauSutra : TaddhitaAffixSutra(
    "5.1.71", "यज्ञर्त्विग्भ्यां घखञौ",
    "यज्ञ से घ और ऋत्विज् से खञ् अर्हति अर्थ में होते हैं।",
    setOf(DerivationalMeaning.ARHATI), listOf("घ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("यज्ञ", "ऋत्विज्")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("यज्ञ")) "घ" else "खञ्")
}
