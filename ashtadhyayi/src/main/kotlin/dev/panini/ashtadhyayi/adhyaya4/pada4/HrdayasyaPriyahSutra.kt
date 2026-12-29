package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.95 हृदयस्य प्रियः: हृद्य, with हृद् by 6.3.50. */
object HrdayasyaPriyahSutra : TaddhitaAffixSutra(
    "4.4.95", "हृदयस्य प्रियः",
    "हृदय से उसका प्रिय अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.PRIYA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हृदय")
}
