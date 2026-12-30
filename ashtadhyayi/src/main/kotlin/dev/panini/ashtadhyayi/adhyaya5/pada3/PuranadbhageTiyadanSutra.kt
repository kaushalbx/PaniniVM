package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.48 पूरणाद्भागे तीयादन्: द्वितीय, तृतीय. */
object PuranadbhageTiyadanSutra : TaddhitaAffixSutra(
    "5.3.48", "पूरणाद्भागे तीयादन्",
    "द्वितीय, तृतीय से सूत्र के अर्थ में अन् होता है।",
    setOf(DerivationalMeaning.PURANA_BHAGA), listOf("अन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्वितीय", "तृतीय")
}
