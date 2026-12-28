package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.98 वत्सांसाभ्यां कामबले: वत्सल, अंसल. */
object VatsamsabhyamKamabaleSutra : TaddhitaAffixSutra(
    "5.2.98", "वत्सांसाभ्यां कामबले",
    "वत्स और अंस से स्नेह और बल अर्थ में लच् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("लच्"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वत्स", "अंस")
}
