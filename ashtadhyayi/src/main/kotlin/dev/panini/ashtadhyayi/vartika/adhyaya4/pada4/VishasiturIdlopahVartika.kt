package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.49: वैशस्त्र. */
object VishasiturIdlopahVartika : TaddhitaAffixSutra(
    "vartika:4.4.49:vishasitur-idlopah", "विशसितुरिड्लोपश्च",
    "विशसितृ से उसके धर्म्य अर्थ में अञ् होता है और इट् का लोप होता है।",
    setOf(DerivationalMeaning.DHARMYA), listOf("अञ्"), blocks = setOf("4.4.49"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("विशसितृ")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "विशस्तृ")
}
