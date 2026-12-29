package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.142 शम्याष्ट्लञ्: शामील. */
object ShamyashtlanSutra : TaddhitaAffixSutra(
    "4.3.142", "शम्याष्ट्लञ्",
    "शमी से प्रकृत अर्थ में ट्लञ् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("ट्लञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शमी")
}
