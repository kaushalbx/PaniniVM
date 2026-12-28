package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.41 धर्मं चरति: धार्मिक; आधर्मिक by its vārttika. */
object DharmamCaratiSutra : TaddhitaAffixSutra(
    "4.4.41", "धर्मं चरति",
    "धर्म (और अधर्म) से आचरण करता है अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.DHARMAM_CARATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("धर्म", "अधर्म")
}
