package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.46 पात्रात् ष्ठन्: पात्रिक. */
object PatratShthanSutra : TaddhitaAffixSutra(
    "5.1.46", "पात्रात् ष्ठन्",
    "पात्र से उसके वाप के अर्थ में ष्ठन् होता है।",
    setOf(DerivationalMeaning.VAPA), listOf("ष्ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पात्र")
}
