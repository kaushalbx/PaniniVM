package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.95 राजनि युधिकृञः: राजयुध्वन्, राजकृत्वन्. */
object RajaniYudhikrnahSutra : KrtAffixSutra(
    "3.2.95", "राजनि युधिकृञः",
    "भूत में राजन् उपपद रहते युध्, कृ से क्वनिप् होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्वनिँप्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("राजन्") && it.root("युध्", "कृ")
}
