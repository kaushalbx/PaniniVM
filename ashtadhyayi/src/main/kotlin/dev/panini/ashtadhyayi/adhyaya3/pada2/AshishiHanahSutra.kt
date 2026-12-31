package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.2.49 आशिषि हनः: तिमिह, शत्रुह, शत्रुघात.
 *
 * Vārttika: `KarmaniSamiCaVartika`.
 */
object AshishiHanahSutra : KrtAffixSutra(
    "3.2.49", "आशिषि हनः",
    "आशीर्वाद में कर्म उपपद रहते हन् से ड होता है।",
    senses = setOf(DerivationalMeaning.ASHIS),
    affixes = listOf("ड"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("हन्")
}
