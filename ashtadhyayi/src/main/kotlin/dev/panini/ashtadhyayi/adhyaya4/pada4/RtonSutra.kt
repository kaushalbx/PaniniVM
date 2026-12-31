package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 4.4.49 ऋतोऽञ्: पौत्र, औद्गात्र.
 *
 * Vārttikas: `VibhajayiturNilopahVartika`, `VishasiturIdlopahVartika`, `NaracCaVartika`.
 */
object RtonSutra : TaddhitaAffixSutra(
    "4.4.49", "ऋतोऽञ्",
    "सूत्र में कहे शब्दों से उसके धर्म्य के अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.DHARMYA), listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.last() == Svara.R
}
