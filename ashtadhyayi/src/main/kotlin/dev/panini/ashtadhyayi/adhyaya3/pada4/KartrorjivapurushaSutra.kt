package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.43 कर्त्रोर्जीवपुरुषयोर्नशिवहोः: जीवनाशं नश्यति, पुरुषवाहं वहति. */
object KartrorjivapurushaSutra : KrtAffixSutra(
    "3.4.43", "कर्त्रोर्जीवपुरुषयोर्नशिवहोः",
    "कर्तृवाचक जीव, पुरुष उपपद रहते नश्, वह् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.kartrUpapada && (it.up("जीव") && it.root("नश्") || it.up("पुरुष") && it.root("वह्"))
}
