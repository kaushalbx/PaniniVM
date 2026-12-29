package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.129 गोधाया ढ्रक्: गौधेर. */
object GodhayaDhrakSutra : TaddhitaAffixSutra(
    "4.1.129", "गोधाया ढ्रक्",
    "गोधा से प्रकृत अर्थ में ढ्रक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढ्रक्"), blocks = setOf("4.1.120"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गोधा")
}
