package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.33 अग्नेर्ढक्: आग्नेय; by the vārttika of 4.2.8 of अग्नि and कलि in every sense before 4.4.2. */
object AgnerDhakSutra : TaddhitaAffixSutra(
    "4.2.33", "अग्नेर्ढक्",
    "अग्नि से सास्य देवता अर्थ में ढक् होता है।",
    TaddhitaArtha.pragdivyatiya, listOf("ढक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अग्नि", "कलि")
}
