package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.25 मुद्गादण्: मौद्ग. */
object MudgadAnSutra : TaddhitaAffixSutra(
    "4.4.25", "मुद्गादण्",
    "मुद्ग से संसृष्ट अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.SAMSRSHTA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मुद्ग")
}
