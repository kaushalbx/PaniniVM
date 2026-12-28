package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.2 ह्वावामश्च: स्वर्गह्वाय, तन्तुवाय, धान्यमाय. */
object HvavamashCaSutra : KrtAffixSutra(
    "3.2.2", "ह्वावामश्च",
    "ह्वे, वे, मा से कर्म उपपद रहते अण् होता है, क नहीं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अण्"), bars = setOf("3.2.3"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("ह्वे", "वे", "मा", "माङ्")
}
