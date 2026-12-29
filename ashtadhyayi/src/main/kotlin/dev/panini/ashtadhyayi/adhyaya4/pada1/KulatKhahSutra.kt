package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.139 कुलात्खः: कुलीन, आढ्यकुलीन. */
object KulatKhahSutra : TaddhitaAffixSutra(
    "4.1.139", "कुलात्खः",
    "कुल और कुलान्त से अपत्य में ख होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ख"), blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुल") || stem.endsWith("कुल") && !stem.isIn("नकुल", "आकुल", "व्याकुल", "संकुल")
}
