package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.81 मासाद्वयसि यत्खञौ: मास्य, मासीन. */
object MasadvayasiYatkhanauSutra : TaddhitaAffixSutra(
    "5.1.81", "मासाद्वयसि यत्खञौ",
    "मास से उतनी आयु वाले के अर्थ में यत् और खञ् होता है।",
    setOf(DerivationalMeaning.VAYASI), listOf("यत्", "खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मास")
}
