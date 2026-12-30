package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.61 सप्तनोऽञ् छन्दसि: साप्त. */
object SaptanonChandasiSutra : TaddhitaAffixSutra(
    "5.1.61", "सप्तनोऽञ् छन्दसि",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.ASYA_PARIMANA), listOf("अञ्"), blocks = setOf("5.1.22"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सप्तन्") && state.says(DerivationalEnvironment.CHANDAS) && state.says(DerivationalEnvironment.VARGA)
}
