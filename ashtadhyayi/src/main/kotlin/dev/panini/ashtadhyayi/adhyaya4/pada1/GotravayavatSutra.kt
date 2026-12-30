package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.79 गोत्रावयवात्: पौणिक्या, भौणिक्या, मौखर्या, of families counted as a गोत्र, though the vowel before the last is light. */
object GotravayavatSutra : StriAffixSutra(
    "4.1.79", "गोत्रावयवात्",
    "पुणिक, भुणिक, मुखर जैसे कुलनामों के अण् और इञ् को ष्यङ् होता है।",
    "ष्यङ्", blocks = setOf("4.1.4", "4.1.15", "4.1.63", "4.1.65"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.madeWith("अण्", "इञ्") && state.says(DerivationalEnvironment.GOTRA) && stem.isIn("पौणिकि", "भौणिकि", "मौखरि")

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.stemBecomes(stem, stem.varnas.dropLast(1))
}
