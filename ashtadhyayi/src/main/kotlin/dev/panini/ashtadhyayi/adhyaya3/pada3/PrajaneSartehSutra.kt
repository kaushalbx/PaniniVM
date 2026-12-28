package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.71 प्रजने सर्तेः: उपसर. */
object PrajaneSartehSutra : KrtAffixSutra(
    "3.3.71", "प्रजने सर्तेः",
    "प्रथम गर्भ-ग्रहण में सृ से अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"), bars = setOf("3.3.17"),
) {
    override fun applies(it: KrtAsk) = it.root("सृ") && it.says(PRAJANA)
}
