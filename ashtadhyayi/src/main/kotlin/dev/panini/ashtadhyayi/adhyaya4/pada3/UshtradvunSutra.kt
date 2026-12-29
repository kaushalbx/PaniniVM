package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.157 उष्ट्राद्वुञ्: औष्ट्रक. */
object UshtradvunSutra : TaddhitaAffixSutra(
    "4.3.157", "उष्ट्राद्वुञ्",
    "उष्ट्र से प्रकृत अर्थ में वुञ् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("वुञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उष्ट्र")
}
