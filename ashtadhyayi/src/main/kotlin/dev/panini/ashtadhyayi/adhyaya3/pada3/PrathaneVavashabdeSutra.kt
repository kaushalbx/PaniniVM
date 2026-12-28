package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.33 प्रथने वावशब्दे: विस्तार, विस्तर. */
object PrathaneVavashabdeSutra : KrtAffixSutra(
    "3.3.33", "प्रथने वावशब्दे",
    "शब्द से भिन्न के विस्तार में वि-स्तॄ से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "वि" && it.root("स्तॄ") && it.says(PRATHANA)
}
