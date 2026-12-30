package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.134 गोत्रचरणाच्छ्लाघात्याकारतदवेतेषु: गार्गक, काठक. */
object GotracaranacchlaghatyakaratadaveteSutra : TaddhitaAffixSutra(
    "5.1.134", "गोत्रचरणाच्छ्लाघात्याकारतदवेतेषु",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में वुञ् होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("वुञ्"), blocks = setOf("5.1.119", "5.1.124"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = (state.says(DerivationalEnvironment.CARANA) || state.says(DerivationalEnvironment.GOTRA) || stem.isGotra()) && state.says(DerivationalEnvironment.SHLAGHADI)
}
