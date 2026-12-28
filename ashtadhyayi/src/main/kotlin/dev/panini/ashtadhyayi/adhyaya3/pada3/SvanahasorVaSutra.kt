package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.62 स्वनहसोर्वा: स्वान, हास. */
object SvanahasorVaSutra : KrtAffixSutra(
    "3.3.62", "स्वनहसोर्वा",
    "उपसर्ग-रहित स्वन्, हस् से विकल्प से अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("स्वन्", "हस्")
}
