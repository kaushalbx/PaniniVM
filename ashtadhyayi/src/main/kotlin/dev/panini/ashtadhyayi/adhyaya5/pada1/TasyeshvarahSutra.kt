package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.42 तस्येश्वरः: सार्वभौम, पार्थिव; the affixes are those of 5.1.41. */
object TasyeshvarahSutra : TaddhitaAffixSutra(
    "5.1.42", "तस्येश्वरः",
    "सर्वभूमि और पृथिवी से उसका ईश्वर अर्थ में अण् और अञ् होते हैं।",
    setOf(DerivationalMeaning.ISHVARA), listOf("अण्"), general = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सर्वभूमि", "पृथिवी")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("पृथिवी")) "अञ्" else "अण्")
}
