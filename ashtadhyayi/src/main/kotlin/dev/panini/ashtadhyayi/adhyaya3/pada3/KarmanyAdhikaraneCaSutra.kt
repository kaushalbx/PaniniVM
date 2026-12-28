package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.93 कर्मण्यधिकरणे च: जलधि, शरधि. */
object KarmanyAdhikaraneCaSutra : KrtAffixSutra(
    "3.3.93", "कर्मण्यधिकरणे च",
    "कर्म उपपद रहते अधिकरण में घु-संज्ञक धातु से कि होता है।",
    senses = setOf(DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("कि"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("दा", "धा")
}
