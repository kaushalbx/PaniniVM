package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.65 धनहिरण्यात्कामे: धनक, हिरण्यक. */
object DhanahiranyatKameSutra : TaddhitaAffixSutra(
    "5.2.65", "धनहिरण्यात्कामे",
    "धन और हिरण्य से उसकी इच्छा के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.KAMA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("धन", "हिरण्य")
}
