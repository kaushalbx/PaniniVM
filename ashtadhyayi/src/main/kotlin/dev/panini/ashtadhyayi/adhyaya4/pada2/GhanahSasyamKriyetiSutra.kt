package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.58 घञः सास्यां क्रियेति ञः: श्यैनंपात, तैलंपात. */
object GhanahSasyamKriyetiSutra : TaddhitaAffixSutra(
    "4.2.58", "घञः सास्यां क्रियेति ञः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ञ होता है।",
    setOf(DerivationalMeaning.ASYAM_KRIYA), listOf("ञ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("घञ्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "श्येनपात" -> state.stemBecomes(stem, "श्येनम्पात")
        "तिलपात" -> state.stemBecomes(stem, "तिलम्पात")
        else -> state
    }
}
