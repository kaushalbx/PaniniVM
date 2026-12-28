package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.30 कॄ धान्ये: उत्कार, निकार. */
object KrDhanyeSutra : KrtAffixSutra(
    "3.3.30", "कॄ धान्ये",
    "धान्य के विषय में उद्, नि-पूर्वक कॄ से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("उद्", "नि") && it.root("कॄ") && it.says(DHANYA)
}
