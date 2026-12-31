package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.1.132 योपधाद्गुरूपोत्तमाद्वुञ्: रामणीयक, वासनीयक.
 *
 * Vārttika: `SahayadVaVartika`.
 */
object YopadhadGurupottamadVunySutra : TaddhitaAffixSutra(
    "5.1.132", "योपधाद्गुरूपोत्तमाद्वुञ्",
    "यकार-उपधा और गुरु-उपोत्तम वाले से भाव-कर्म में वुञ् होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("वुञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = endsLikeRamaniya(stem)
}
