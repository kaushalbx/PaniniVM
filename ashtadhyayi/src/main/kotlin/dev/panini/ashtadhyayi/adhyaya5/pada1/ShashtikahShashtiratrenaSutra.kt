package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.90 षष्टिकाः षष्टिरात्रेण पच्यन्ते: षष्टिक. */
object ShashtikahShashtiratrenaSutra : TaddhitaAffixSutra(
    "5.1.90", "षष्टिकाः षष्टिरात्रेण पच्यन्ते",
    "षष्टिरात्र से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.PACYANTE), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("षष्टिरात्र")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "षष्टिरात्र" -> state.stemBecomes(stem, "षष्टि")
        else -> state
    }
}
