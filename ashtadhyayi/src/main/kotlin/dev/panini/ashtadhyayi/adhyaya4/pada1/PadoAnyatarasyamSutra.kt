package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.8 पादोऽन्यतरस्याम्: द्विपदी or द्विपाद्, of a woman with two feet. */
object PadoAnyatarasyamSutra : StriAffixSutra(
    "4.1.8", "पादोऽन्यतरस्याम्",
    "कृतसमासान्त पाद् अन्त वाले प्रातिपदिक से विकल्प से ङीप् होता है।",
    "ङीप्", vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("पाद") && stem.varnas.lastOrNull() == Vyanjana.DA
}
