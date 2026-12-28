package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.126 गोत्रचरणाद्वुञ्: औपगवक, काठक. */
object GotracaranadVunySutra : TaddhitaAffixSutra(
    "4.3.126", "गोत्रचरणाद्वुञ्",
    "गोत्र और चरणवाची से तस्येदम् अर्थ में वुञ् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("वुञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.GOTRA) || state.says(DerivationalEnvironment.CARANA)
}
