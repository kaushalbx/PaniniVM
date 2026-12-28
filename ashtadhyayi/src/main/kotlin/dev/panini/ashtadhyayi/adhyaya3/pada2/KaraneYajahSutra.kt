package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.85 करणे यजः: अग्निष्टोमयाजिन्. */
object KaraneYajahSutra : KrtAffixSutra(
    "3.2.85", "करणे यजः",
    "भूत में करण उपपद रहते यज् से णिनि होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("णिनिँ"),
) {
    override fun applies(it: KrtAsk) = it.karana && it.root("यज्")
}
