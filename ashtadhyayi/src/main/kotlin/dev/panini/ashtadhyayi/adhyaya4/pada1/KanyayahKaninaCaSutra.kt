package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.116 कन्यायाः कनीन च: कानीन (कर्ण, व्यास). */
object KanyayahKaninaCaSutra : TaddhitaAffixSutra(
    "4.1.116", "कन्यायाः कनीन च",
    "कन्या से अपत्य में अण् और कन्या को कनीन होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("अण्"), blocks = setOf("4.1.121", "4.1.120"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कन्या")
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "कनीन")
}
