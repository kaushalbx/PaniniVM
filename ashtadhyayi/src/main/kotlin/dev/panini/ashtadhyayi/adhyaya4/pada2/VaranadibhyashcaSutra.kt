package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.82 वरणादिभ्यश्च: वरणा, शिरीष, कटुकबदरी. */
object VaranadibhyashcaSutra : TaddhitaLukSutra(
    "4.2.82", "वरणादिभ्यश्च",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    TaddhitaArtha.caturartha,
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.inGana(101) || stem.isIn("शिरीष", "कटुकबदरी", "काञ्ची")
}
