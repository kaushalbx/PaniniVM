package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.68 प्रमदसंमदौ हर्षे: प्रमद, प्रमाद. */
object PramadasammadauHarsheSutra : KrtAffixSutra(
    "3.3.68", "प्रमदसंमदौ हर्षे",
    "हर्ष में प्रमद और संमद होते हैं।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("प्र", "सम्") && it.root("मद्") && it.says(HARSHA)
}
