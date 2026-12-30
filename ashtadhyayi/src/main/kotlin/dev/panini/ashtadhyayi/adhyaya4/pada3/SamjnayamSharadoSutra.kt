package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.27 संज्ञायां शरदो वुञ्: शारदक. */
object SamjnayamSharadoSutra : TaddhitaAffixSutra(
    "4.3.27", "संज्ञायां शरदो वुञ्",
    "शरद् से सूत्र के अर्थ में वुञ् होता है।",
    setOf(DerivationalMeaning.JATA), listOf("वुञ्"), blocks = setOf("4.3.16", "4.3.11"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शरद्") && state.says(DerivationalEnvironment.SAMJNA_VISHAYA)
}
