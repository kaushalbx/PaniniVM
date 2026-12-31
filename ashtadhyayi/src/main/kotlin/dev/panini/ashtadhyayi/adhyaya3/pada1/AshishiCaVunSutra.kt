package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.150 आशिषि च: जीवतात् जीवकः, नन्दतात् नन्दकः. */
object AshishiCaVunSutra : KrtAffixSutra(
    "3.1.150", "आशिषि च",
    "आशीर्वाद में धातुमात्र से वुन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("वुन्"), bars = setOf("*"),
) {
    /** मेनका has ए by the vārttika नशिमन्योरलिट्येत्वम् (6.4.120). */
    override fun readyForm(ask: KrtAsk): String? = if (ask.root("मन्")) "मेनक" else null
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.ASHIH) && !it.says(DerivationalEnvironment.SAMJNA)
}
