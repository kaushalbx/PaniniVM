package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.49 ग्रीष्मावरसमाद्वुञ्: ग्रैष्मक, आवरसमक. */
object GrishmavarasamadvunSutra : TaddhitaAffixSutra(
    "4.3.49", "ग्रीष्मावरसमाद्वुञ्",
    "ग्रीष्म, अवरसमा से उस काल में देय ऋण के अर्थ में वुञ् होता है।",
    setOf(DerivationalMeaning.DEYA_RNA), listOf("वुञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ग्रीष्म", "अवरसमा")
}
