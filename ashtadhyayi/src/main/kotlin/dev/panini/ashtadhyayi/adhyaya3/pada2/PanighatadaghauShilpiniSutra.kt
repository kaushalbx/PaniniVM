package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.2.55 पाणिघताडघौ शिल्पिनि: पाणिघ, ताडघ.
 *
 * Vārttika: `RajaghaUpasankhyanamVartika`.
 */
object PanighatadaghauShilpiniSutra : KrtAffixSutra(
    "3.2.55", "पाणिघताडघौ शिल्पिनि",
    "शिल्पी कर्ता हो तो पाणिघ और ताडघ निपातन हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("टक्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("पाणि", "ताड") && it.root("हन्") && it.says(SHILPIN)

    override fun rootForm(ask: KrtAsk): String? = "घ्"
}
