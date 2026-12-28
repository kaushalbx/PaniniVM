package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.99 उपसर्गे च संज्ञायाम्: प्रज. */
object UpasargeCaSamjnayamSutra : KrtAffixSutra(
    "3.2.99", "उपसर्गे च संज्ञायाम्",
    "भूत में उपसर्ग उपपद रहते संज्ञा में जन् से ड होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("ड"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.pres.isNotEmpty() && it.says(SAMJNA) && it.root("जन्")
}
