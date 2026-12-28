package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.94 ग्रामाद्यखञौ: ग्राम्य, ग्रामीण. */
object GramadYakhanyauSutra : TaddhitaAffixSutra(
    "4.2.94", "ग्रामाद्यखञौ",
    "ग्राम से य और खञ् शैषिक अर्थों में होते हैं।",
    TaddhitaArtha.shaishika, listOf("य", "खञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ग्राम")
}
