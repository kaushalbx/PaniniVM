package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.58 स्पृशोऽनुदके क्विन्: घृतस्पृश्, उदकस्पर्श. */
object SprshoAnudakeKvinSutra : KrtAffixSutra(
    "3.2.58", "स्पृशोऽनुदके क्विन्",
    "उदक से भिन्न सुबन्त उपपद रहते स्पृश् से क्विँन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क्विन्"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && !it.up("उदक") && it.root("स्पृश्")
}
