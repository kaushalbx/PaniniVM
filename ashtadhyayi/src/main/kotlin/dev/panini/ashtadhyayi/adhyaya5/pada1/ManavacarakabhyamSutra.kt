package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.11 माणवचरकाभ्यां खञ्: माणवीन, चारकीण. */
object ManavacarakabhyamSutra : TaddhitaAffixSutra(
    "5.1.11", "माणवचरकाभ्यां खञ्",
    "माणव, चरक से प्रकृत अर्थ में खञ् होता है।",
    setOf(DerivationalMeaning.HITA), listOf("खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("माणव", "चरक")
}
