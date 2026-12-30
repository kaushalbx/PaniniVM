package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.105 अजर्यं संगतम्: न जीर्यत्यजर्यमार्यसंगतम्; otherwise अजरिता. */
object AjaryamSamgatamSutra : KrtAffixSutra(
    "3.1.105", "अजर्यं संगतम्",
    "मैत्री अर्थ में नञ्-पूर्वक जॄ से कर्ता में यत् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("यत्"),
) {
    override fun applies(it: KrtAsk) = it.root("जॄष्", "जॄ") && it.up("नञ्") && it.says(DerivationalEnvironment.SANGATA)
    override fun readyForm(ask: KrtAsk) = "अजर्य"
}
