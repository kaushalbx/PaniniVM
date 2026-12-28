package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.44 क्षेमप्रियमद्रेऽण् च: क्षेमङ्कर, प्रियङ्कर. */
object KshemapriyamadreAnCaSutra : KrtAffixSutra(
    "3.2.44", "क्षेमप्रियमद्रेऽण् च",
    "क्षेम, प्रिय, मद्र उपपद रहते कृ से अण् और खच् होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अण्", "खच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("क्षेम", "प्रिय", "मद्र") && it.root("कृ")
}
