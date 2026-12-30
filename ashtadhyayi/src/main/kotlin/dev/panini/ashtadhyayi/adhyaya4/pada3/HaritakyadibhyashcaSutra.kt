package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.167 हरीतक्यादिभ्यश्च: हरीतकी, कोशातकी, द्राक्षा. */
object HaritakyadibhyashcaSutra : TaddhitaLukSutra(
    "4.3.167", "हरीतक्यादिभ्यश्च",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.PHALA), blocks = setOf("4.3.163"),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.inGana(130)
}
