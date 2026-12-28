package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.19 पूर्वे कर्तरि: पूर्वसर, पूर्वसार. */
object PurveKartariSutra : KrtAffixSutra(
    "3.2.19", "पूर्वे कर्तरि",
    "कर्ता-वाची पूर्व उपपद रहते सृ से ट होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ट"),
) {
    override fun applies(it: KrtAsk) = it.up("पूर्व") && it.kartrUpapada && it.root("सृ")
}
