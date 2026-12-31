package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.4.20 त्रेर्मम्नित्यम्: पक्त्रिम, कृत्रिम, after the क्त्रि of 3.3.88.
 *
 * Vārttika: `BhavapratyayantadImapVartika`.
 */
object TrerMamNityamSutra : TaddhitaAffixSutra(
    "4.4.20", "त्रेर्मम्नित्यम्",
    "क्त्रि-अन्त से उससे निर्वृत्त अर्थ में मप् नित्य होता है।",
    setOf(DerivationalMeaning.NIRVRTTA), listOf("मप्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = "क्त्रि" in stem.sourceSuffixUpadeshas
}
