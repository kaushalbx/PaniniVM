package dev.panini.ashtadhyayi.vartika.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.3.108: to name what a root means, ण्वुल्: आशिका, शायिका, आसिका. The speaker states the affix, as other words name an act too. */
object DhatvarthanirdesheNvulVartika : KrtAffixSutra(
    "vartika:3.3.108:dhatvartha-nirdeshe", "धात्वर्थनिर्देशे ण्वुल् वक्तव्यः",
    "धातु का अर्थ बताने के लिए ण्वुल् होता है: आशिका, शायिका।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("ण्वुल्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.affix == "ण्वुल्" && it.upapada == null
}
