package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.2.162 विदिभिदिच्छिदेः कुरच्: विन्दु, भिदुर, छिदुर.
 *
 * Vārttika: `VyadhehSamprasaranamVartika`.
 */
object VidibhidicchidehKuracSutra : KrtAffixSutra(
    "3.2.162", "विदिभिदिच्छिदेः कुरच्",
    "विद्, भिद्, छिद् से शील अर्थ में कुरच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("कुरच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("विद्", "भिद्", "छिद्")
}
