package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.2.99 कापिश्याः ष्फक्: कापिशायन.
 *
 * Vārttika: `BahlyurdipardibhyashCaVartika`.
 */
object KapishyahShphakSutra : TaddhitaAffixSutra(
    "4.2.99", "कापिश्याः ष्फक्",
    "कापिशी से शैषिक अर्थ में ष्फक् होता है।",
    TaddhitaArtha.shaishika, listOf("ष्फक्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कापिशी")
}
