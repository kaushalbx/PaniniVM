package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.155 जल्पभिक्षकुट्टलुण्टवृङः षाकन्: जल्पाक, भिक्षाक, वराक. */
object JalpabhikshakuttaShakanSutra : KrtAffixSutra(
    "3.2.155", "जल्पभिक्षकुट्टलुण्टवृङः षाकन्",
    "जल्प्, भिक्ष्, कुट्ट्, लुण्ट्, वृङ् से शील अर्थ में षाकन् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("षाकन्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("जल्प्", "कुट्ट्", "लुण्ट्", "वृ", "भिक्ष्")
}
