package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.40 पुत्राच्छ च: पुत्रीय, पुत्र्य. */
object PutracchaCaSutra : TaddhitaAffixSutra(
    "5.1.40", "पुत्राच्छ च",
    "पुत्र से उसके निमित्त के अर्थ में छ और यत् होता है।",
    setOf(DerivationalMeaning.NIMITTA), listOf("छ", "यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पुत्र")
}
