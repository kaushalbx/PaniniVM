package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.52 प्रे वणिजाम्: तुलाप्रग्राह or तुलाप्रग्रह. */
object PreVanijamSutra : KrtAffixSutra(
    "3.3.52", "प्रे वणिजाम्",
    "वणिक्-सम्बन्धी अर्थ में प्र-पूर्वक ग्रह् से विकल्प से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.pre == "प्र" && it.root("ग्रह्") && it.says(VANIJ)
}
