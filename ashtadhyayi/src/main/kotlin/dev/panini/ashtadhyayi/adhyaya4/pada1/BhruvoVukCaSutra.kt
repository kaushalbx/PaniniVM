package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.125 भ्रुवो वुक् च: भ्रौवेय. */
object BhruvoVukCaSutra : TaddhitaAffixSutra(
    "4.1.125", "भ्रुवो वुक् च",
    "भ्रू से प्रकृत अर्थ में ढक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("भ्रू")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "भ्रू" -> state.stemBecomes(stem, "भ्रूव्")
        else -> state
    }
}
