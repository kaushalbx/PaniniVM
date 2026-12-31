package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.65 विन्मतोर्लुक्: स्रजिष्ठ, स्रजीयस्, त्वचिष्ठ, त्वचीयस्. */
object VinmatorlukSutra : TaddhitaAffixSutra(
    "5.3.65", "विन्मतोर्लुक्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में इष्ठन् विकल्प से होता है।",
    setOf(DerivationalMeaning.VIBHAJYA, DerivationalMeaning.ATISHAYANA), listOf("इष्ठन्", "ईयसुँन्"), vibhasha = true, blocks = setOf("5.3.55", "5.3.57"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("विनिँ", "मतुँप्")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (state.context.requestedMeaning == DerivationalMeaning.VIBHAJYA) "ईयसुँन्" else "इष्ठन्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "स्रग्विन्" -> state.stemBecomes(stem, "स्रज्")
        "त्वग्वत्" -> state.stemBecomes(stem, "त्वच्")
        else -> state
    }
}
