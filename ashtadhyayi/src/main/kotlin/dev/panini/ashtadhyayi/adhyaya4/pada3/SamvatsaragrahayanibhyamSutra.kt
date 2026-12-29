package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.50 संवत्सराग्रहायणीभ्यां ठञ् च: सांवत्सरिक, सांवत्सरक, आग्रहायणिक, आग्रहायणक. */
object SamvatsaragrahayanibhyamSutra : TaddhitaAffixSutra(
    "4.3.50", "संवत्सराग्रहायणीभ्यां ठञ् च",
    "संवत्सर, आग्रहायणी से उस काल में देय ऋण के अर्थ में ठञ् और वुञ् होता है।",
    setOf(DerivationalMeaning.DEYA_RNA), listOf("ठञ्", "वुञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("संवत्सर", "आग्रहायणी")
}
