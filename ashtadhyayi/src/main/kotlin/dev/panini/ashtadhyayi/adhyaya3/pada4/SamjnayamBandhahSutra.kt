package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.42 संज्ञायाम्: क्रौञ्चबन्धं बद्धः, मयूरिकाबन्धम्, अट्टालिकाबन्धम्. */
object SamjnayamBandhahSutra : KrtAffixSutra(
    "3.4.42", "संज्ञायाम्",
    "संज्ञा में बन्ध् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.root("बन्ध्") && it.says(DerivationalEnvironment.SAMJNA)
}
