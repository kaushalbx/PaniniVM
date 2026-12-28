package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.33 परिमाणे पचः: प्रस्थम्पच, द्रोणम्पच. */
object ParimanePacahSutra : KrtAffixSutra(
    "3.2.33", "परिमाणे पचः",
    "परिमाणवाची कर्म उपपद रहते पच् से खश् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("पच्") && it.says(PARIMANA_VACANA)
}
