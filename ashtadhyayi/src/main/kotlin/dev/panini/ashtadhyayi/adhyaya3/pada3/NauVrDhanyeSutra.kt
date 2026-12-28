package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.48 नौ वृ धान्ये: नीवार, long by 6.3.122. */
object NauVrDhanyeSutra : KrtAffixSutra(
    "3.3.48", "नौ वृ धान्ये",
    "धान्य अर्थ में नि-पूर्वक वृ से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "नि" && it.root("वृ") && it.says(DHANYA)

    override val longUpasarga get() = true
}
