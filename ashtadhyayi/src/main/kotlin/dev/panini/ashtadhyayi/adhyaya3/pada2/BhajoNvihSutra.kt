package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.62 भजो ण्विः: अर्धभाज्, प्रभाज्. */
object BhajoNvihSutra : KrtAffixSutra(
    "3.2.62", "भजो ण्विः",
    "सुबन्त या उपसर्ग उपपद रहते भज् से ण्वि होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण्वि"),
) {
    override fun applies(it: KrtAsk) = (it.upapada != null || it.pres.isNotEmpty()) && it.root("भज्")
}
