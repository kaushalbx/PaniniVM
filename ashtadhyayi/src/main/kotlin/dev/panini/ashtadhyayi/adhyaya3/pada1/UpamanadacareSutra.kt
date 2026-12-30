package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.10 उपमानादाचारे: पुत्रीयति छात्रम्, प्रावारीयति कम्बलम्; with a place too: प्रासादीयति कुट्याम्. */
object UpamanadacareSutra : NamadhatuSutra(
    "3.1.10", "उपमानादाचारे",
    "उपमानवाचक कर्म से आचार अर्थ में क्यच् होता है।",
    DerivationalMeaning.ACARA, "क्यच्", blocks = setOf("3.1.11"),
) {
    override fun takes(stem: String, context: DerivationState) = context.says(DerivationalEnvironment.UPAMANA_KARMAN) || context.says(DerivationalEnvironment.UPAMANA_ADHIKARANA)
}
