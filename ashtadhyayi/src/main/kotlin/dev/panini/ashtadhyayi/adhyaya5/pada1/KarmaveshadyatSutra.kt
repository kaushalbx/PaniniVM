package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.100 कर्मवेषाद्यत्: कर्मण्य, वेष्य. */
object KarmaveshadyatSutra : TaddhitaAffixSutra(
    "5.1.100", "कर्मवेषाद्यत्",
    "कर्मन्, वेष से उससे सुशोभित के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.SAMPADIN), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कर्मन्", "वेष")
}
