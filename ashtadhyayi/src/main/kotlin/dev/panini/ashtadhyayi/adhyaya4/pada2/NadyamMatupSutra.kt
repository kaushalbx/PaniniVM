package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.85 नद्यां मतुप्: उदुम्बरावत्, मशकावत्, इक्षुमत्, द्रुमत्. */
object NadyamMatupSutra : TaddhitaAffixSutra(
    "4.2.85", "नद्यां मतुप्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में मतुप् होता है।",
    TaddhitaArtha.caturartha, listOf("मतुँप्"), blocks = setOf("4.2.91", "4.2.80", "4.2.90", "4.2.71", "4.2.72", "4.2.73"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.NADI)
}
