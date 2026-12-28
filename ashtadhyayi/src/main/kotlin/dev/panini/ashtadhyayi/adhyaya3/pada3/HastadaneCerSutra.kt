package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.40 हस्तादाने चेरस्तेये: प्रचाय, प्रचय. */
object HastadaneCerSutra : KrtAffixSutra(
    "3.3.40", "हस्तादाने चेरस्तेये",
    "हाथ से लेने में चि से घञ् होता है, चोरी में नहीं।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.root("चि") && it.says(HASTADANA)
}
