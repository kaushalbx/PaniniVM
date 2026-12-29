package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.109 सोदराद्यः: सोदर्य. */
object SodaradyahSutra : TaddhitaAffixSutra(
    "4.4.109", "सोदराद्यः",
    "सोदर से वहाँ सोये हुए के अर्थ में य होता है।",
    setOf(DerivationalMeaning.SHAYITA), listOf("य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सोदर")
}
