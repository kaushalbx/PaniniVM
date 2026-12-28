package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.77 स्थः क च: शंस्था. */
object SthahKaCaSutra : KrtAffixSutra(
    "3.2.77", "स्थः क च",
    "सुबन्त उपपद रहते स्था से क और क्विप् होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क", "क्विप्"), bars = setOf("3.2.4", "3.2.14"),
) {
    override fun applies(it: KrtAsk) = it.up("शम्") && it.root("स्था")
}
