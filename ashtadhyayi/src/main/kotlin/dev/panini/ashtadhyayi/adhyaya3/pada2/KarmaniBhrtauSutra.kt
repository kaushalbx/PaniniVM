package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.22 कर्मणि भृतौ: कर्मकर. */
object KarmaniBhrtauSutra : KrtAffixSutra(
    "3.2.22", "कर्मणि भृतौ",
    "वेतन अर्थ में कर्मन् शब्द उपपद रहते कृ से ट होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ट"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("कर्मन्") && it.root("कृ") && it.says(BHRTI)
}
