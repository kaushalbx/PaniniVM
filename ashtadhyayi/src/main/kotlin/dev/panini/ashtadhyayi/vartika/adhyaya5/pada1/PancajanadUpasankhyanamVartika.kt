package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.9: पञ्चजनीन. */
object PancajanadUpasankhyanamVartika : TaddhitaAffixSutra(
    "vartika:5.1.9:pancajanad-upasankhyanam", "पञ्चजनादुपसंख्यानम्",
    "पञ्चजन से उसके लिए हितकर अर्थ में ख होता है।",
    setOf(DerivationalMeaning.HITA), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पञ्चजन")
}
