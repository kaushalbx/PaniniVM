package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.53 रश्मौ च: प्रग्राह or प्रग्रह. */
object RashmauCaSutra : KrtAffixSutra(
    "3.3.53", "रश्मौ च",
    "लगाम अर्थ में प्र-पूर्वक ग्रह् से विकल्प से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.pre == "प्र" && it.root("ग्रह्") && it.says(RASHMI)
}
