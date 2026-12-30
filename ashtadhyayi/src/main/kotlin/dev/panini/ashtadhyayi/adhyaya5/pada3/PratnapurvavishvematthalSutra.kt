package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.111 प्रत्नपूर्वविश्वेमात्थाल् छन्दसि: प्रत्नथा, पूर्वथा, विश्वथा, इमथा. */
object PratnapurvavishvematthalSutra : TaddhitaAffixSutra(
    "5.3.111", "प्रत्नपूर्वविश्वेमात्थाल् छन्दसि",
    "प्रत्न, पूर्व, विश्व, इम से सूत्र के अर्थ में थाल् होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("थाल्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("प्रत्न", "पूर्व", "विश्व", "इम") && state.says(DerivationalEnvironment.CHANDAS)
}
