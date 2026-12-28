package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.112 आक्रोशे नञ्यनिः: अकरणि. */
object AkrosheNanyAnihSutra : KrtAffixSutra(
    "3.3.112", "आक्रोशे नञ्यनिः",
    "शाप में नञ् उपपद रहते अनि होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("अनि"), bars = setOf("3.3.100"),
) {
    override fun applies(it: KrtAsk) = it.up("अ") && it.says(AKROSHA)
}
