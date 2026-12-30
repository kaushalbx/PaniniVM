package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.124 मायायामण्: आसुर. */
object MayayamanSutra : TaddhitaAffixSutra(
    "4.4.124", "मायायामण्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("अण्"), blocks = setOf("4.4.123"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("असुर") && state.says(DerivationalEnvironment.CHANDAS) && state.says(DerivationalEnvironment.MAYA)
}
