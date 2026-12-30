package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.113 ऐकागारिकट् चौरे: ऐकागारिक. */
object AikagarikatCaureSutra : TaddhitaAffixSutra(
    "5.1.113", "ऐकागारिकट् चौरे",
    "एकागार से सूत्र के अर्थ में इकट् होता है।",
    setOf(DerivationalMeaning.PRAYOJANA), listOf("इकट्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("एकागार") && state.says(DerivationalEnvironment.CAURA)

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "एकागार" -> state.stemBecomes(stem, "ऐकागार")
        else -> state
    }
}
