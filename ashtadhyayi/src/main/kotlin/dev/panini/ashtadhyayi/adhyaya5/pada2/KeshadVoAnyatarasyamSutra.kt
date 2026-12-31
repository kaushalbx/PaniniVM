package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.2.109 केशाद्वोऽन्यतरस्याम्: केशव / केशिन् / केशिक / केशवत्.
 *
 * Vārttika: `VaprakaraneAnyebhyahVartika`.
 */
object KeshadVoAnyatarasyamSutra : TaddhitaAffixSutra(
    "5.2.109", "केशाद्वोऽन्यतरस्याम्",
    "केश से मत्वर्थ में व विकल्प से होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("व"), vibhasha = true, blocks = setOf("5.2.115", "5.2.121"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("केश", "अर्णस्")
    /** अर्णसो लोपश्च (vārttika): अर्णव. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = if (stem.isIn("अर्णस्")) state.deleteTermVarnas(stem.id, stem.varnas.lastIndex, 1, sutra) else state
}
