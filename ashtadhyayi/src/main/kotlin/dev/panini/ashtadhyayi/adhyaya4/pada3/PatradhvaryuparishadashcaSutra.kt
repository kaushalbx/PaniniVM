package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.123 पत्राध्वर्युपरिषदश्च: आश्व, आध्वर्यव, पारिषद. */
object PatradhvaryuparishadashcaSutra : TaddhitaAffixSutra(
    "4.3.123", "पत्राध्वर्युपरिषदश्च",
    "अश्व, उष्ट्र, गर्दभ, अध्वर्यु आदि से प्रकृत अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अश्व", "उष्ट्र", "गर्दभ", "अध्वर्यु", "परिषद्")
}
