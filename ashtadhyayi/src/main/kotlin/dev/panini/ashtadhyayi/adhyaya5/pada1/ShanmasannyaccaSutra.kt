package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.83 षण्मासाण्ण्यच्च: षाण्मास्य, षण्मास्य. */
object ShanmasannyaccaSutra : TaddhitaAffixSutra(
    "5.1.83", "षण्मासाण्ण्यच्च",
    "षण्मास से उतनी आयु वाले के अर्थ में ण्य और यप् होता है।",
    setOf(DerivationalMeaning.VAYASI), listOf("ण्य", "यप्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("षण्मास")
}
