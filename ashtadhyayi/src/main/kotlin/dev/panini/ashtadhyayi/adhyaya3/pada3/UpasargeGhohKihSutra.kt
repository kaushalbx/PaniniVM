package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.92 उपसर्गे घोः किः: प्रदि, प्रधि, सन्धि. */
object UpasargeGhohKihSutra : KrtAffixSutra(
    "3.3.92", "उपसर्गे घोः किः",
    "उपसर्ग-पूर्वक घु-संज्ञक धातु से कि होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("कि"),
) {
    override fun applies(it: KrtAsk) = (it.pres.isNotEmpty() || it.up("अन्तर्")) && it.root("दा", "धा")
}
