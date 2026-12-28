package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.67 जनसनखनक्रमगमो विट्: अब्जा, गोजा, गोषा, कूपखा, दधिक्रा, अग्रेगा, with आ by 6.4.41. */
object JanasanakhanaVitSutra : KrtAffixSutra(
    "3.2.67", "जनसनखनक्रमगमो विट्",
    "छन्द में सुबन्त उपपद रहते जन्, सन्, खन्, क्रम्, गम् से विट् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("विट्"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.says(CHANDAS) && it.root("जन्", "सन्", "खन्", "क्रम्", "गम्")
}
