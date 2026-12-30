package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.61 वाहः: प्रष्ठौही, दित्यौही, with 6.4.132. */
object VahahSutra : StriAffixSutra(
    "4.1.61", "वाहः",
    "ण्विप्रत्ययान्त वाह् अन्त वाले प्रातिपदिक से ङीष् होता है।",
    "ङीष्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("वाह्") && stem.varnas.lastOrNull() == Vyanjana.HA
}
