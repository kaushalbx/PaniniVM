package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.54 वृणोतेराच्छादने: प्रावार or प्रवर. */
object VrnoterAcchadaneSutra : KrtAffixSutra(
    "3.3.54", "वृणोतेराच्छादने",
    "आच्छादन अर्थ में प्र-पूर्वक वृ से विकल्प से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.pre == "प्र" && it.root("वृ") && it.says(ACCHADANA_VISHESHA)

    override val longUpasarga get() = true
}
