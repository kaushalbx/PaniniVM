package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.89 ट्वितोऽथुच्: वेपथु, श्वयथु, क्षवथु. */
object TvitoAthucSutra : KrtAffixSutra(
    "3.3.89", "ट्वितोऽथुच्",
    "टु-इत् वाले धातु से भाव में अथुच् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अथुच्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.upadesha.startsWith("टु")
}
