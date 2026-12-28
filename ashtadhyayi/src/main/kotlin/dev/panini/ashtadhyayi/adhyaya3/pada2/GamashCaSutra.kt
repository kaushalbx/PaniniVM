package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.47 गमश्च: सुतङ्गम. */
object GamashCaSutra : KrtAffixSutra(
    "3.2.47", "गमश्च",
    "संज्ञा में सुबन्त उपपद रहते गम् से खच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.says(SAMJNA) && it.root("गम्")
}
