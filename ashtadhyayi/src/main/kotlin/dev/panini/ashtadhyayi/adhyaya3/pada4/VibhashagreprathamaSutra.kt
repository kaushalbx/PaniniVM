package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.24 विभाषाऽग्रेप्रथमपूर्वेषु: अग्रे भोजं व्रजति, अग्रे भुक्त्वा व्रजति. The affix is not अम् alone, so by 2.2.20 no compound is made. */
object VibhashagreprathamaSutra : KrtAffixSutra(
    "3.4.24", "विभाषाऽग्रेप्रथमपूर्वेषु",
    "अग्रे, प्रथमम्, पूर्वम् के योग में क्त्वा और णमुल् विकल्प से होते हैं।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्", "क्त्वा"),
) {
    override fun applies(it: KrtAsk) = it.up("अग्रे", "प्रथमम्", "पूर्वम्")
    override fun staysApart(affix: String) = true
}
