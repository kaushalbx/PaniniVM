package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.106 ढश्छन्दसि: सभेय. */
object DhashchandasiSutra : TaddhitaAffixSutra(
    "4.4.106", "ढश्छन्दसि",
    "सभा से सूत्र के अर्थ में ढ होता है।",
    setOf(DerivationalMeaning.TATRA_SADHU), listOf("ढ"), blocks = setOf("4.4.105"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सभा") && state.says(DerivationalEnvironment.CHANDAS)
}
