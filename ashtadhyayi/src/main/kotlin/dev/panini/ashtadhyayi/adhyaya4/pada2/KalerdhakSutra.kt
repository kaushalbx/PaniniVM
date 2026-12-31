package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.2.8 कलेर्ढक्: कालेय.
 *
 * Vārttika: `TiyadIkakVartika`.
 */
object KalerdhakSutra : TaddhitaAffixSutra(
    "4.2.8", "कलेर्ढक्",
    "कलि से प्रकृत अर्थ में ढक् होता है।",
    setOf(DerivationalMeaning.DRSHTA_SAMA), listOf("ढक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कलि")
}
