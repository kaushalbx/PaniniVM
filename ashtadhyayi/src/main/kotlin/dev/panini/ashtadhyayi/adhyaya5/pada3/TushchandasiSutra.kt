package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.59 तुश्छन्दसि: करिष्ठ, दोहीयस्. */
object TushchandasiSutra : TaddhitaAffixSutra(
    "5.3.59", "तुश्छन्दसि",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में इष्ठन् विकल्प से होता है।",
    setOf(DerivationalMeaning.VIBHAJYA, DerivationalMeaning.ATISHAYANA), listOf("इष्ठन्", "ईयसुँन्"), vibhasha = true, blocks = setOf("5.3.55", "5.3.57"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS) && stem.madeWith("तृच्", "तृन्")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (state.context.requestedMeaning == DerivationalMeaning.VIBHAJYA) "ईयसुँन्" else "इष्ठन्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "दोग्धृ" -> state.stemBecomes(stem, "दोह्")
        else -> state
    }
}
