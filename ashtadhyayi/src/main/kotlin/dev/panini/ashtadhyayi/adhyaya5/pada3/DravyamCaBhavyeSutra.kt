package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.104 द्रव्यं च भव्ये: द्रव्य, one with the makings of a prince. */
object DravyamCaBhavyeSutra : TaddhitaAffixSutra(
    "5.3.104", "द्रव्यं च भव्ये",
    "द्रु से योग्य के अर्थ में द्रव्य निपातित है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्रु")
}
