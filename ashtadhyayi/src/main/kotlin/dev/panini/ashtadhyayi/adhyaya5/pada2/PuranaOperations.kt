package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.derivation.*

/** The stem, the augment that begins डट् as [sutra] teaches it, and डट् (5.2.48). */
internal fun DerivationState.withPurana(stem: DerivationTerm, augment: String, sutra: String): DerivationState = copy(terms = listOf(stem,
    DerivationTerm("purana_agama", augment, TermKind.AGAMA, upadesha = augment, createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA),
    DerivationTerm("purana_dat", "डट्", TermKind.PRATYAYA, upadesha = "डट्", createdBySutra = "5.2.48", itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)))
