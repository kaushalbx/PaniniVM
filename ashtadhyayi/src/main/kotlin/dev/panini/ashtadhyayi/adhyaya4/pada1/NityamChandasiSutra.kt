package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.46 नित्यं छन्दसि: always बह्वी in the Veda. */
object NityamChandasiSutra : StriAffixSutra(
    "4.1.46", "नित्यं छन्दसि",
    "छन्द में बह्वादि से नित्य ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4", "4.1.45"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.CHANDAS) && stem.inGana(49)
}
