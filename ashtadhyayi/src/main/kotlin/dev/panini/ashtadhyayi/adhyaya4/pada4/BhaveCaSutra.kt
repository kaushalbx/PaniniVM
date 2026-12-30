package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.144 भावे च: शिवताति, अरिष्टताति. */
object BhaveCaSutra : TaddhitaAffixSutra(
    "4.4.144", "भावे च",
    "शिव, शम्, अरिष्ट से सूत्र के अर्थ में तातिल् होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("तातिल्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शिव", "शम्", "अरिष्ट") && state.says(DerivationalEnvironment.CHANDAS)
}
