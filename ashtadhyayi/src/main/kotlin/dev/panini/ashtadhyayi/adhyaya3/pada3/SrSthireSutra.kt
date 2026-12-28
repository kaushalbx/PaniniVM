package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.17 सृ स्थिरे: सार. */
object SrSthireSutra : KrtAffixSutra(
    "3.3.17", "सृ स्थिरे",
    "स्थायी कर्ता में सृ से घञ् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.root("सृ") && it.says(STHIRA)
}
