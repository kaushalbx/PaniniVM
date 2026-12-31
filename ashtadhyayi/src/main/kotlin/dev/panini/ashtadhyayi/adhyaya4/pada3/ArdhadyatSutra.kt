package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.3.4 अर्धाद्यत्: अर्ध्य.
 *
 * Vārttika: `SapurvapadatThanVartika`.
 */
object ArdhadyatSutra : TaddhitaAffixSutra(
    "4.3.4", "अर्धाद्यत्",
    "अर्ध से शैषिक अर्थ में यत् होता है।",
    TaddhitaArtha.shaishika, listOf("यत्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अर्ध")
}
