package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.50 समासत्तौ: केशग्राहं युध्यन्ते, हस्तग्राहम्. */
object SamasattauSutra : KrtAffixSutra(
    "3.4.50", "समासत्तौ",
    "निकटता में सप्तम्यन्त या तृतीयान्त उपपद रहते धातु से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = (it.adhikarana || it.karana) && it.says(DerivationalEnvironment.YUDDHA)
}
