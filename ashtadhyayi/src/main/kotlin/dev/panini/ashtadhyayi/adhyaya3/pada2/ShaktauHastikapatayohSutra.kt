package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.54 शक्तौ हस्तिकपाटयोः: हस्तिघ्न, कपाटघ्न. */
object ShaktauHastikapatayohSutra : KrtAffixSutra(
    "3.2.54", "शक्तौ हस्तिकपाटयोः",
    "शक्ति अर्थ में हस्तिन्, कपाट उपपद रहते हन् से टक् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("टक्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("हस्तिन्", "कपाट") && it.root("हन्") && it.says(SHAKTI)
}
