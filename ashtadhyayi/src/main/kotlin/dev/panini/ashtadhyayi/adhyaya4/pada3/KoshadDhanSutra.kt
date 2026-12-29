package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.42 कोशाड्ढञ्: कौशेय, silk; a fixed word, so not of the worm or of what is in a scabbard. */
object KoshadDhanSutra : TaddhitaAffixSutra(
    "4.3.42", "कोशाड्ढञ्",
    "कोश से संभूत अर्थ में ढञ् होता है।",
    setOf(DerivationalMeaning.SAMBHUTA), listOf("ढञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कोश")
}
