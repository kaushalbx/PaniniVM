package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.18 पुरोऽग्रतोऽग्रेषु सर्तेः: पुरःसर, अग्रतःसर, अग्रेसर. */
object PuroAgratoAgreshuSartehSutra : KrtAffixSutra(
    "3.2.18", "पुरोऽग्रतोऽग्रेषु सर्तेः",
    "पुरस्, अग्रतस्, अग्रे उपपद रहते सृ से ट होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ट"),
) {
    override fun applies(it: KrtAsk) = it.up("पुरस्", "अग्रतस्", "अग्रे") && it.root("सृ")
}
