package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.127 वयस्यासु मूर्ध्नो मतुप्: मूर्धन्वत्. */
object VayasyasuMurdhnoSutra : TaddhitaAffixSutra(
    "4.4.127", "वयस्यासु मूर्ध्नो मतुप्",
    "मूर्धन्वत् से सूत्र के अर्थ में मतुप् होता है।",
    setOf(DerivationalMeaning.ISHTAKA), listOf("मतुँप्"), blocks = setOf("4.4.125"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मूर्धन्वत्") && state.says(DerivationalEnvironment.VAYASYA)

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "मूर्धन्वत्" -> state.stemBecomes(stem, "मूर्धन्")
        else -> state
    }
}
