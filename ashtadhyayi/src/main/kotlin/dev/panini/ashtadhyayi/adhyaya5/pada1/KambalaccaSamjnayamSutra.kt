package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.3 कम्बलाच्च संज्ञायाम्: कम्बल्य, कम्बलीय. */
object KambalaccaSamjnayamSutra : TaddhitaAffixSutra(
    "5.1.3", "कम्बलाच्च संज्ञायाम्",
    "कम्बल से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.HITA, DerivationalMeaning.TADARTHA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कम्बल") && state.says(DerivationalEnvironment.SAMJNA_VISHAYA)
}
