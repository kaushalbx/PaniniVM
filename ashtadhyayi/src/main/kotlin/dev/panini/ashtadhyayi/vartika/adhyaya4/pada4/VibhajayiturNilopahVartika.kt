package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.49: वैभाजित्र. */
object VibhajayiturNilopahVartika : TaddhitaAffixSutra(
    "vartika:4.4.49:vibhajayitur-nilopah", "विभाजयितुर्णिलोपश्च",
    "विभाजयितृ से उसके धर्म्य अर्थ में अञ् होता है और णि का लोप होता है।",
    setOf(DerivationalMeaning.DHARMYA), listOf("अञ्"), blocks = setOf("4.4.49"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("विभाजयितृ")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "विभाजितृ")
}
