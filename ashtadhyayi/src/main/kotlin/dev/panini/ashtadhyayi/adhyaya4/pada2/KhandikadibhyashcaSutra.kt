package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.45 खण्डिकादिभ्यश्च: खाण्डिक, वाडव. */
object KhandikadibhyashcaSutra : TaddhitaAffixSutra(
    "4.2.45", "खण्डिकादिभ्यश्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("अञ्"), blocks = setOf("4.2.47"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(73)
}
