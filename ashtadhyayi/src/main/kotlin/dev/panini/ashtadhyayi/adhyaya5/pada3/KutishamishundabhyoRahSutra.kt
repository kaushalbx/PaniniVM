package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.88 कुटीशमीशुण्डाभ्यो रः: कुटीर, शमीर, शुण्डार. */
object KutishamishundabhyoRahSutra : TaddhitaAffixSutra(
    "5.3.88", "कुटीशमीशुण्डाभ्यो रः",
    "कुटी, शमी और शुण्डा से छोटे के अर्थ में र होता है।",
    setOf(DerivationalMeaning.HRASVA), listOf("र"), blocks = setOf("5.3.86"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुटी", "शमी", "शुण्डा")
}
