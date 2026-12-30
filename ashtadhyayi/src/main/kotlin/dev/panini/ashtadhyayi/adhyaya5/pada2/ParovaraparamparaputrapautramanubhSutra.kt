package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.10 परोवरपरम्परपुत्रपौत्रमनुभवति: परोवरीण, परम्परीण, पुत्रपौत्रीण. */
object ParovaraparamparaputrapautramanubhSutra : TaddhitaAffixSutra(
    "5.2.10", "परोवरपरम्परपुत्रपौत्रमनुभवति",
    "परोवर, परम्पर, पुत्रपौत्र से सूत्र के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.ANUBHAVATI), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परोवर", "परम्पर", "पुत्रपौत्र")
}
