package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.39 व्युपयोः शेतेः पर्याये: विशाय, उपशाय. */
object VyupayohShetehSutra : KrtAffixSutra(
    "3.3.39", "व्युपयोः शेतेः पर्याये",
    "बारी के अर्थ में वि, उप-पूर्वक शी से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("वि", "उप") && it.root("शी") && it.says(PARYAYA)
}
