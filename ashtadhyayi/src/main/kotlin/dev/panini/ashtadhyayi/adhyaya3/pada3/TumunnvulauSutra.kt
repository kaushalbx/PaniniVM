package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.10 तुमुन्ण्वुलौ क्रियायां क्रियार्थायाम्: भोक्तुं व्रजति, भोजको व्रजति. */
object TumunnvulauSutra : KrtAffixSutra(
    "3.3.10", "तुमुन्ण्वुलौ क्रियायां क्रियार्थायाम्",
    "क्रियार्थ क्रिया उपपद रहते तुमुन् और ण्वुल् होते हैं।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("तुमुन्", "ण्वुल्"), general = true,
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.says(DerivationalEnvironment.KRIYARTHA)
}
