package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.143 विभाषा ग्रहः: ग्राहः, ग्रहः; ग्राहः for what lives in water, ग्रहः for a planet. भू also: भावः, भवः. */
object VibhashaGrahahSutra : KrtAffixSutra(
    "3.1.143", "विभाषा ग्रहः",
    "ग्रह् से विकल्प से ण होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण", "अच्"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.root("ग्रह्", "भू") && it.pres.isEmpty() && !it.says(DerivationalEnvironment.GEHA)
    override fun affixesFor(ask: KrtAsk) = when {
        ask.says(DerivationalEnvironment.JALA) -> listOf("ण")
        ask.says(DerivationalEnvironment.NAKSHATRA) -> listOf("अच्")
        else -> affixes
    }
}
