package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.70 अक्षेषु ग्लहः: ग्लह. */
object AksheshuGlahahSutra : KrtAffixSutra(
    "3.3.70", "अक्षेषु ग्लहः",
    "पासों के विषय में ग्रह् से अप् और र् को ल् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.root("ग्रह्") && it.says(DYUTA)

    override fun rootForm(ask: KrtAsk): String? = "ग्लह्"
}
