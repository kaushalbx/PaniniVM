package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.26 अवोदोर्नियः: अवनाय, उन्नाय. */
object AvodorNiyahSutra : KrtAffixSutra(
    "3.3.26", "अवोदोर्नियः",
    "अव, उद्-पूर्वक नी से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("अव", "उद्") && it.root("नी")
}
