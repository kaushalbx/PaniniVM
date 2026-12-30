package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.133 कच्छादिभ्यश्च: काच्छ, सैन्धव, वार्णव. */
object KacchadibhyashcaSutra : TaddhitaAffixSutra(
    "4.2.133", "कच्छादिभ्यश्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    TaddhitaArtha.shaishika, listOf("अण्"), blocks = setOf("4.2.125", "4.2.124", "4.2.126", "4.2.127", "4.2.132", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(110)
}
