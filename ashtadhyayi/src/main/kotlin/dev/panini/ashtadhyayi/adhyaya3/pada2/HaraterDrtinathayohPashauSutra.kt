package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.25 हरतेर्दृतिनाथयोः पशौ: दृतिहरि, नाथहरि. */
object HaraterDrtinathayohPashauSutra : KrtAffixSutra(
    "3.2.25", "हरतेर्दृतिनाथयोः पशौ",
    "पशु कर्ता हो तो दृति और नाथ उपपद रहते हृ से इन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("इन्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("दृति", "नाथ") && it.root("हृ") && it.says(PASHU)
}
