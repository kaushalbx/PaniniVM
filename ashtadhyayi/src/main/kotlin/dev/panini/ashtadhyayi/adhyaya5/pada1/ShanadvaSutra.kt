package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.1.35 शाणाद्वा: अध्यर्धशाण्य, अध्यर्धशाण.
 * Vārttika: `ShatacCetiVartika`.
 */
object ShanadvaSutra : TaddhitaAffixSutra(
    "5.1.35", "शाणाद्वा",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में यत् विकल्प से होता है।",
    TaddhitaArtha.arhiya, listOf("यत्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isAdhyardhaOrDvigu(state) && stem.endsWith("शाण")
}
