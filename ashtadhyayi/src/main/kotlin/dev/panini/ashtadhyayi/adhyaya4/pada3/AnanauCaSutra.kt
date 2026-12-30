package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.33 अणञौ च: सैन्धव, आपकर. */
object AnanauCaSutra : TaddhitaAffixSutra(
    "4.3.33", "अणञौ च",
    "सिन्धु, अपकर से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.JATA), listOf("अण्"), vibhasha = true, blocks = setOf("4.3.32"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सिन्धु", "अपकर")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when (stem.surface) { "अपकर" -> "अञ्"; else -> "अण्" })
}
