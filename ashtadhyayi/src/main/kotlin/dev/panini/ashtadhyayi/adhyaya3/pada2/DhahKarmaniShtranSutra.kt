package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.181 धः कर्मणि ष्ट्रन्: धात्र. */
object DhahKarmaniShtranSutra : KrtAffixSutra(
    "3.2.181", "धः कर्मणि ष्ट्रन्",
    "धे और धा से कर्म में ष्ट्रन् होता है।",
    senses = setOf(DerivationalMeaning.KARMAN_ARTHA),
    affixes = listOf("ष्ट्रन्"),
) {
    override fun applies(it: KrtAsk) = it.root("धा", "धे")
}
