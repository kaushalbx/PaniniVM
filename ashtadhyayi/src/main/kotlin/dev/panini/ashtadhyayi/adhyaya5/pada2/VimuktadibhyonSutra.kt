package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.61 विमुक्तादिभ्योऽण्: वैमुक्त, दैवासुर. */
object VimuktadibhyonSutra : TaddhitaAffixSutra(
    "5.2.61", "विमुक्तादिभ्योऽण्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.ADHYAYA_ANUVAKA), listOf("अण्"), blocks = setOf("5.2.59", "5.2.60"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(173)
}
