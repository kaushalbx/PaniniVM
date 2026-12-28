package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.98 व्रजयजोर्भावे क्यप्: व्रज्या, इज्या. */
object VrajayajorBhaveKyapSutra : KrtAffixSutra(
    "3.3.98", "व्रजयजोर्भावे क्यप्",
    "व्रज्, यज् से स्त्रीलिङ्ग भाव में क्यप् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("व्रज्", "यज्")
}
