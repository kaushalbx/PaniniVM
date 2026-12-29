package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.101 वस्तेर्ढञ्: वास्तेय. */
object VasterDhanSutra : TaddhitaAffixSutra(
    "5.3.101", "वस्तेर्ढञ्",
    "वस्ति से उसके समान के अर्थ में ढञ् होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("ढञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वस्ति")
}
