package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.18 दध्नष्ठक्: दाधिक. */
object DadhnashthakSutra : TaddhitaAffixSutra(
    "4.2.18", "दध्नष्ठक्",
    "दधि से सूत्र के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.SAMSKRTA_BHAKSHA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दधि")
}
