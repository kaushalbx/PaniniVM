package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.75 पथः ष्कन्: पथिक. */
object PathahShkanSutra : TaddhitaAffixSutra(
    "5.1.75", "पथः ष्कन्",
    "पथिन् से उसे जाने वाले के अर्थ में ष्कन् होता है।",
    setOf(DerivationalMeaning.YATI), listOf("ष्कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पथिन्")
}
