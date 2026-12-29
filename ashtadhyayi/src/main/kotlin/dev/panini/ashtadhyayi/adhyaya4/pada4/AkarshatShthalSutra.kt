package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.9 आकर्षात् ष्ठल्: आकर्षिक. */
object AkarshatShthalSutra : TaddhitaAffixSutra(
    "4.4.9", "आकर्षात् ष्ठल्",
    "आकर्ष से प्रकृत अर्थ में ष्ठल् होता है।",
    setOf(DerivationalMeaning.CARATI), listOf("ष्ठल्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आकर्ष")
}
