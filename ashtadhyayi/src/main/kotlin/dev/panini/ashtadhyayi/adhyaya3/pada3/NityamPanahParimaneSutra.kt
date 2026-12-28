package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.66 नित्यं पणः परिमाणे: पण, पाण. */
object NityamPanahParimaneSutra : KrtAffixSutra(
    "3.3.66", "नित्यं पणः परिमाणे",
    "परिमाण में पण् से नित्य अप् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.root("पण्") && it.says(PARIMANA_VACANA)
}
