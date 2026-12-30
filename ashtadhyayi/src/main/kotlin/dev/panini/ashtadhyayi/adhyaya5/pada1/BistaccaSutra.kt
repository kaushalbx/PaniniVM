package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.31 बिस्ताच्च: द्विबिस्त, द्विबैस्तिक. */
object BistaccaSutra : TaddhitaLukSutra(
    "5.1.31", "बिस्ताच्च",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् विकल्प से होता है।",
    TaddhitaArtha.arhiya, vibhasha = true, blocks = setOf("5.1.28"),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("द्विबिस्त", "त्रिबिस्त", "बहुबिस्त")
}
