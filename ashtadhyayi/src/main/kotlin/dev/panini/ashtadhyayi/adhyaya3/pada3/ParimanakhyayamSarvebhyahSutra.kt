package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.3.20 परिमाणाख्यायां सर्वेभ्यः: निश्चाय, कार.
 *
 * Vārttika: `DarajarauKartariVartika`.
 */
object ParimanakhyayamSarvebhyahSutra : KrtAffixSutra(
    "3.3.20", "परिमाणाख्यायां सर्वेभ्यः",
    "परिमाण का बोध होने पर सब धातुओं से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.says(PARIMANA_VACANA) && !it.root("पण्")
}
