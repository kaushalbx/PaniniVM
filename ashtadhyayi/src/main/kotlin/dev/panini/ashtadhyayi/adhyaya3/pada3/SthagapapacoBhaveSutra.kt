package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.95 स्थागापापचो भावे: प्रस्थिति, उद्गीति, प्रपीति. */
object SthagapapacoBhaveSutra : KrtAffixSutra(
    "3.3.95", "स्थागापापचो भावे",
    "स्था, गै, पा, पच् से स्त्रीलिङ्ग भाव में क्तिन् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("क्तिन्"), bars = setOf("3.3.106"),
) {
    override fun applies(it: KrtAsk) = it.root("स्था", "गै", "पा", "पच्")
}
