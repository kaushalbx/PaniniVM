package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.104 सिकताशर्कराभ्यां च: सैकत, शार्कर. */
object SikatasharkarabhyamCaSutra : TaddhitaAffixSutra(
    "5.2.104", "सिकताशर्कराभ्यां च",
    "सिकता और शर्करा से मत्वर्थ में अण् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सिकता", "शर्करा")
}
