package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.31 नते नासिकायाः संज्ञायां टीटञ्नाटज्भ्रटचः: अवटीट, अवनाट, अवभ्रट. */
object NateNasikayahSamjnayamSutra : TaddhitaAffixSutra(
    "5.2.31", "नते नासिकायाः संज्ञायां टीटञ्नाटज्भ्रटचः",
    "अव से सूत्र के अर्थ में टीटच् और नाटच् और भ्रटच् होता है।",
    setOf(DerivationalMeaning.NASIKA_NATA), listOf("टीटच्", "नाटच्", "भ्रटच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अव")
}
