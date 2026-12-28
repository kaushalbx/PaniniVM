package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.133 अर्हः प्रशंसायाम्: अर्हत्. */
object ArhahPrashamsayamSutra : KrtAffixSutra(
    "3.2.133", "अर्हः प्रशंसायाम्",
    "प्रशंसा में अर्ह् से शतृ होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("शतृँ"),
) {
    override fun applies(it: KrtAsk) = it.says(STUTI_KARTR) && it.root("अर्ह्")
}
