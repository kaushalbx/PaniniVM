package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.toVarnas

/** 4.4.95 हृदयस्य प्रियः: हृद्य, with हृद् by 6.3.50. */
object HrdayasyaPriyahSutra : TaddhitaAffixSutra(
    "4.4.95", "हृदयस्य प्रियः",
    "हृदय से उसका प्रिय अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.PRIYA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हृदय")

    /** 6.3.50 हृदयस्य हृल्लेखयदण्लासेषु gives हृद् before यत्. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) =
        state.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, "हृद्".toVarnas(), emptyMap(), "6.3.50")
}
