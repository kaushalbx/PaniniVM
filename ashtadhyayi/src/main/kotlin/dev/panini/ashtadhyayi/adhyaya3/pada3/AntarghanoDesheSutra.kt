package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.78 अन्तर्घनो देशे: अन्तर्घन. */
object AntarghanoDesheSutra : KrtAffixSutra(
    "3.3.78", "अन्तर्घनो देशे",
    "देश अर्थ में अन्तर्-पूर्वक हन् से अप् और घन आदेश होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.up("अन्तर्") && it.root("हन्") && it.says(DESHA)

    override fun rootForm(ask: KrtAsk): String? = "घन्"
}
