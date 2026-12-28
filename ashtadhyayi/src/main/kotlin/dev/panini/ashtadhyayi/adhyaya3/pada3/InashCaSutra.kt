package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.21 इङश्च: अध्याय. */
object InashCaSutra : KrtAffixSutra(
    "3.3.21", "इङश्च",
    "इङ् से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.id == "02.0041"
}
