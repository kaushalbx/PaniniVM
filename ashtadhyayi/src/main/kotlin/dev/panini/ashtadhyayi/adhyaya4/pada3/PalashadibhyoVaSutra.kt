package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.141 पलाशादिभ्यो वा: पालाश, खादिर, शैंशप, शैरीष. */
object PalashadibhyoVaSutra : TaddhitaAffixSutra(
    "4.3.141", "पलाशादिभ्यो वा",
    "पलाशादि से विकार और अवयव में अञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("अञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पलाश", "खदिर", "शिंशपा", "स्पन्दन", "करीर", "शिरीष", "यवास", "विकङ्कत")
}
