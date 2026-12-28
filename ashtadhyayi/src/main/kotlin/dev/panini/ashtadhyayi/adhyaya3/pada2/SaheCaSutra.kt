package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.96 सहे च: सहयुध्वन्, सहकृत्वन्. */
object SaheCaSutra : KrtAffixSutra(
    "3.2.96", "सहे च",
    "भूत में सह उपपद रहते युध्, कृ से क्वनिप् होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्वनिँप्"),
) {
    override fun applies(it: KrtAsk) = it.up("सह") && it.root("युध्", "कृ")
}
