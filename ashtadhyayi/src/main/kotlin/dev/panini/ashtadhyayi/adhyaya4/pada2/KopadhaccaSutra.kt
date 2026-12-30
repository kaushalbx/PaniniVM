package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.79 कोपधाच्च: कार्णवेष्टक, कार्कवाकव, त्रैशङ्कव. */
object KopadhaccaSutra : TaddhitaAffixSutra(
    "4.2.79", "कोपधाच्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    TaddhitaArtha.caturartha, listOf("अण्"), blocks = setOf("4.2.71", "4.2.73"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isKopadha()
}
