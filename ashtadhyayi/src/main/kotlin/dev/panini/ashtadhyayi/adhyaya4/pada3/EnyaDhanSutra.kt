package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.159 एण्या ढञ्: ऐणेय. */
object EnyaDhanSutra : TaddhitaAffixSutra(
    "4.3.159", "एण्या ढञ्",
    "एणी से प्रकृत अर्थ में ढञ् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("ढञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("एणी")
}
