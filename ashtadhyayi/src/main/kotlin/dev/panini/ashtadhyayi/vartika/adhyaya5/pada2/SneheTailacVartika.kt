package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.29: एरण्डतैल, इङ्गुदतैल, तिलतैल. */
object SneheTailacVartika : TaddhitaAffixSutra(
    "vartika:5.2.29:snehe-tailac", "विकारे स्नेहे तैलच्",
    "बीज के नाम से उसके तेल के अर्थ में तैलच् होता है।",
    setOf(DerivationalMeaning.SNEHA), listOf("तैलच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("एरण्ड", "इङ्गुद", "तिल")
}
