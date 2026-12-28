package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.32 प्रे स्त्रोऽयज्ञे: शङ्खप्रस्तार. */
object PreStroAyajneSutra : KrtAffixSutra(
    "3.3.32", "प्रे स्त्रोऽयज्ञे",
    "यज्ञ-विषय न हो तो प्र-पूर्वक स्तॄ से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "प्र" && it.root("स्तॄ", "स्तृ") && !it.says(YAJNA_VISHAYA)
}
