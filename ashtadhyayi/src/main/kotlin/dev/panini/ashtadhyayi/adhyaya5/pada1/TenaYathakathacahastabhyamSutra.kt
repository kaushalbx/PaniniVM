package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.98 तेन यथाकथाचहस्ताभ्यां णयतौ: याथाकथाच, हस्त्य. */
object TenaYathakathacahastabhyamSutra : TaddhitaAffixSutra(
    "5.1.98", "तेन यथाकथाचहस्ताभ्यां णयतौ",
    "यथाकथाच, हस्त से सूत्र के अर्थ में ण होता है।",
    setOf(DerivationalMeaning.TATRA_DIYATE), listOf("ण"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("यथाकथाच", "हस्त")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when (stem.surface) { "हस्त" -> "यत्"; else -> "ण" })
}
