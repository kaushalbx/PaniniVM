package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.161 द्रोश्च: द्रव्य. */
object DroshcaSutra : TaddhitaAffixSutra(
    "4.3.161", "द्रोश्च",
    "द्रु से प्रकृत अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("यत्"), blocks = setOf("4.3.139"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्रु")
}
