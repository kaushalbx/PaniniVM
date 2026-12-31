package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.1.25 कंसाट्टिठन्: कंसिक.
 *
 * Vārttikas: `ArdhacCaVartika`, `KarshapanatTithanVartika`, `PratishabdashCasyadeshoVartika`.
 */
object KamsattithanSutra : TaddhitaAffixSutra(
    "5.1.25", "कंसाट्टिठन्",
    "कंस से प्रकृत अर्थ में टिठन् होता है।",
    setOf(DerivationalMeaning.KRITA), listOf("टिठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कंस")
}
