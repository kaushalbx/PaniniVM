package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.143 शिवशमरिष्टस्य करे: शिवताति, शंताति, अरिष्टताति. */
object ShivashamarishtasyaSutra : TaddhitaAffixSutra(
    "4.4.143", "शिवशमरिष्टस्य करे",
    "शिव, शम्, अरिष्ट से सूत्र के अर्थ में तातिल् होता है।",
    setOf(DerivationalMeaning.KARA), listOf("तातिल्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शिव", "शम्", "अरिष्ट") && state.says(DerivationalEnvironment.CHANDAS)
}
