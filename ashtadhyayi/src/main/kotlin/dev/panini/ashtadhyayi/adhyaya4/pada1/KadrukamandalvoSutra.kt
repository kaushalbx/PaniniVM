package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.71 कद्रुकमण्डल्वोश्छन्दसि: कद्रू, कमण्डलू in the Veda; also गुग्गुलू, मधू, जतू, पतयालू. */
object KadrukamandalvoSutra : StriAffixSutra(
    "4.1.71", "कद्रुकमण्डल्वोश्छन्दसि",
    "छन्द में कद्रु और कमण्डलु से ऊङ् होता है।",
    "ऊङ्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.CHANDAS) && stem.isIn("कद्रु", "कमण्डलु", "गुग्गुलु", "मधु", "जतु", "पतयालु")
}
