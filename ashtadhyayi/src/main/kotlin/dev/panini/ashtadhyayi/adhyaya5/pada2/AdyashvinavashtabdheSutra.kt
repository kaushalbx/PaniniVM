package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.13 अद्यश्वीनावष्टब्धे: अद्यश्वीन. */
object AdyashvinavashtabdheSutra : TaddhitaAffixSutra(
    "5.2.13", "अद्यश्वीनावष्टब्धे",
    "अद्यश्वस् से सूत्र के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.VIJAYATE), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अद्यश्वस्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "अद्यश्वस्" -> state.stemBecomes(stem, "अद्यश्व")
        else -> state
    }
}
