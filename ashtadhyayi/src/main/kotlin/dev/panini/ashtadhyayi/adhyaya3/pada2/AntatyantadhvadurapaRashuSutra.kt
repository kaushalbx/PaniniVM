package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.48 अन्तात्यन्ताध्वदूरपारसर्वानन्तेषु डः: अन्तग, अत्यन्तग, अध्वग. */
object AntatyantadhvadurapaRashuSutra : KrtAffixSutra(
    "3.2.48", "अन्तात्यन्ताध्वदूरपारसर्वानन्तेषु डः",
    "अन्त आदि उपपद रहते गम् से ड होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ड"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("अन्त", "अत्यन्त", "अध्वन्", "दूर", "पार", "सर्व", "अनन्त") && it.root("गम्")
}
