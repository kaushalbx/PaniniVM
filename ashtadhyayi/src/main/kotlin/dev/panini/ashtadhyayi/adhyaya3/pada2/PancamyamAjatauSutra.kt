package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.98 पञ्चम्यामजातौ: बुद्धिज, संस्कारज, दुःखज. */
object PancamyamAjatauSutra : KrtAffixSutra(
    "3.2.98", "पञ्चम्यामजातौ",
    "भूत में जाति-भिन्न पञ्चम्यन्त उपपद रहते जन् से ड होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("ड"),
) {
    override fun applies(it: KrtAsk) = it.apadana && !it.says(JATI) && it.root("जन्")
}
