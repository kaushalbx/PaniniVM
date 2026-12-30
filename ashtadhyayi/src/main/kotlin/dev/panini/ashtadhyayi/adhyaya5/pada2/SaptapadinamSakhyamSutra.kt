package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.22 साप्तपदीनं सख्यम्: साप्तपदीन. */
object SaptapadinamSakhyamSutra : TaddhitaAffixSutra(
    "5.2.22", "साप्तपदीनं सख्यम्",
    "सप्तपद से सूत्र के अर्थ में खञ् होता है।",
    setOf(DerivationalMeaning.SAKHYA), listOf("खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सप्तपद")
}
