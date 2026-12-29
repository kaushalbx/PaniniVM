package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.39 मृदस्तिकन्: मृत्तिका. */
object MrdasTikanSutra : TaddhitaAffixSutra(
    "5.4.39", "मृदस्तिकन्",
    "मृद् से स्वार्थ में तिकन् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("तिकन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मृद्")
}
