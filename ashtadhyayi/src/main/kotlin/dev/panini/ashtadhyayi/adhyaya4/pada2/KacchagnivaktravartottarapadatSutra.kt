package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.126 कच्छाग्निवक्त्रवर्तोत्तरपदात्: दारुकच्छक, चाक्रवर्तक, सैन्धुवक्त्रक. */
object KacchagnivaktravartottarapadatSutra : TaddhitaAffixSutra(
    "4.2.126", "कच्छाग्निवक्त्रवर्तोत्तरपदात्",
    "सूत्र में कहे शब्दों से शैषिक अर्थ में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = listOf("कच्छ", "अग्नि", "वक्त्र", "वर्त").any(stem::endsWith)
}
