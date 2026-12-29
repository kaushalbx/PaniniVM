package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.41 सर्वभूमिपृथिवीभ्यामणञौ: सार्वभौम, पार्थिव. */
object SarvabhumiprthivibhyamananauSutra : TaddhitaAffixSutra(
    "5.1.41", "सर्वभूमिपृथिवीभ्यामणञौ",
    "सर्वभूमि, पृथिवी से उसके निमित्त के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.NIMITTA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सर्वभूमि", "पृथिवी")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when (stem.surface) {
        "पृथिवी" -> "अञ्"
        else -> "अण्"
    })
}
