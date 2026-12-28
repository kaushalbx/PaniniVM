package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.100 कृञः श च: कृति. */
object KrnahShaCaSutra : KrtAffixSutra(
    "3.3.100", "कृञः श च",
    "कृ से स्त्रीलिङ्ग में श, क्यप् और क्तिन् होते हैं।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("श", "क्यप्", "क्तिन्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("कृ") && !it.nic
}
