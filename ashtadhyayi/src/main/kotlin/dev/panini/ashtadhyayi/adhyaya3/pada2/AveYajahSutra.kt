package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.72 अवे यजः: अवयाज्. */
object AveYajahSutra : KrtAffixSutra(
    "3.2.72", "अवे यजः",
    "मन्त्र में अव-पूर्वक यज् से ण्विन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण्विन्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "अव" && it.says(MANTRA) && it.root("यज्")
}
