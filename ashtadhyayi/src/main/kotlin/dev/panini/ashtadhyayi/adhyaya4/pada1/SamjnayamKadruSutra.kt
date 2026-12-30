package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.72 संज्ञायाम्: कद्रू, कमण्डलू as names. */
object SamjnayamKadruSutra : StriAffixSutra(
    "4.1.72", "संज्ञायाम्",
    "संज्ञा में कद्रु और कमण्डलु से ऊङ् होता है।",
    "ऊङ्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.SAMJNA_VISHAYA) && stem.isIn("कद्रु", "कमण्डलु")
}
