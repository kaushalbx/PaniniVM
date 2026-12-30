package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.11 भाववचनाश्च: पाकाय व्रजति, भूतये व्रजति, पुष्टये व्रजति: घञ्, क्तिन् and the like, as usage has them, so the affix is stated. */
object BhavavacanashCaSutra : KrtAffixSutra(
    "3.3.11", "भाववचनाश्च",
    "क्रियार्थ क्रिया उपपद रहते भाववाचक घञ् आदि भी होते हैं।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("घञ्", "क्तिन्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.says(DerivationalEnvironment.KRIYARTHA) && it.affix in affixes
    override fun affixesFor(ask: KrtAsk) = listOfNotNull(ask.affix)
}
