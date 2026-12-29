package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.69 कडङ्करदक्षिणाच्छ च: कडङ्करीय, कडङ्कर्य, दक्षिणीय, दक्षिण्य. */
object KadankaradakshinacchaSutra : TaddhitaAffixSutra(
    "5.1.69", "कडङ्करदक्षिणाच्छ च",
    "कडङ्कर, दक्षिणा से प्रकृत अर्थ में छ और यत् होता है।",
    setOf(DerivationalMeaning.ARHATI), listOf("छ", "यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कडङ्कर", "दक्षिणा")
}
