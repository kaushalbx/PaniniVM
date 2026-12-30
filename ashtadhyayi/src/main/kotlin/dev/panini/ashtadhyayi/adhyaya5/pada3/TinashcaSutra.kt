package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.56 तिङश्च. */
object TinashcaSutra : TaddhitaAffixSutra(
    "5.3.56", "तिङश्च",
    "सब शब्दों से सूत्र के अर्थ में तमप् होता है।",
    setOf(DerivationalMeaning.VIBHAJYA, DerivationalMeaning.ATISHAYANA), listOf("तमप्"), blocks = setOf("5.3.55", "5.3.57", "5.3.58"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = true && state.says(DerivationalEnvironment.TINGANTA)

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (state.context.requestedMeaning == DerivationalMeaning.VIBHAJYA) "तरप्" else "तमप्")
}
