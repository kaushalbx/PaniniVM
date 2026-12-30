package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.137 कोपधाच्च: तार्कव, तैत्तिडीक, माण्डूक, माधूक. */
object KopadhaccaP43Sutra : TaddhitaAffixSutra(
    "4.3.137", "कोपधाच्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("अण्"), blocks = setOf("4.3.139", "4.3.143", "4.3.144"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isKopadha()
}
