package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.33 खार्या ईकन्: अध्यर्धखारीक, द्विखारीक, द्विकाकिणीक. */
object KharyaIkanSutra : TaddhitaAffixSutra(
    "5.1.33", "खार्या ईकन्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ईकन् होता है।",
    TaddhitaArtha.arhiya, listOf("ईकन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("खारी", "काकिणी") || stem.isAdhyardhaOrDvigu(state) && (stem.endsWith("खारी") || stem.endsWith("काकिणी"))
}
