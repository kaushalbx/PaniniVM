package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.46 प्रे लिप्सायाम्: पात्रप्रग्राह. */
object PreLipsayamSutra : KrtAffixSutra(
    "3.3.46", "प्रे लिप्सायाम्",
    "पाने की इच्छा में प्र-पूर्वक ग्रह् से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "प्र" && it.root("ग्रह्") && it.says(LIPSA)
}
