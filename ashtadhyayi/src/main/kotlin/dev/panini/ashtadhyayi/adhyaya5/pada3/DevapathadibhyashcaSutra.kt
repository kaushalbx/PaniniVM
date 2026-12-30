package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.100 देवपथादिभ्यश्च: देवपथ, हंसपथ, राजपथ. */
object DevapathadibhyashcaSutra : TaddhitaLukSutra(
    "5.3.100", "देवपथादिभ्यश्च",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.PRATIKRTI, DerivationalMeaning.IVARTHA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = affix.upadesha == "कन्" && stem.inGana(190)
}
