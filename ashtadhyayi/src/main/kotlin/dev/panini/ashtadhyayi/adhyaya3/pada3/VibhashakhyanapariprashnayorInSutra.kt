package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.110 विभाषाख्यानपरिप्रश्नयोरिञ् च: पाठिका. */
object VibhashakhyanapariprashnayorInSutra : KrtAffixSutra(
    "3.3.110", "विभाषाख्यानपरिप्रश्नयोरिञ् च",
    "प्रश्न और उत्तर में इञ् और ण्वुल् विकल्प से होते हैं।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("इञ्", "ण्वुल्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.says(PRASHNA_AKHYANA)
}
