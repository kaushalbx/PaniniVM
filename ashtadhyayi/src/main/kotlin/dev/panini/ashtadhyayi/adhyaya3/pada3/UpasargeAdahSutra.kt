package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.59 उपसर्गेऽदः: विघस, प्रघस. */
object UpasargeAdahSutra : KrtAffixSutra(
    "3.3.59", "उपसर्गेऽदः",
    "उपसर्ग-पूर्वक अद् से अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isNotEmpty() && it.root("अद्")
}
