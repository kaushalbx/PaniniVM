package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.105 पुराणप्रोक्तेषु ब्राह्मणकल्पेषु: भाल्लविन्, शाट्यायनिन्, ऐतरेयिन्. */
object PuranaprokteshuBrahmanakalpeshuSutra : TaddhitaAffixSutra(
    "4.3.105", "पुराणप्रोक्तेषु ब्राह्मणकल्पेषु",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में णिनि होता है।",
    setOf(DerivationalMeaning.PROKTA), listOf("णिनिँ"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.PURANA_PROKTA)
}
