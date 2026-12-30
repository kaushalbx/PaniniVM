package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.54 स्वाङ्गेऽध्रुवे: अक्षिनिकाणं जल्पति, भ्रूविक्षेपं कथयति; but उत्क्षिप्य शिरः. */
object SvangeDhruveSutra : KrtAffixSutra(
    "3.4.54", "स्वाङ्गेऽध्रुवे",
    "अध्रुव स्वाङ्ग कर्म उपपद रहते धातु से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.says(DerivationalEnvironment.SVANGA)
}
