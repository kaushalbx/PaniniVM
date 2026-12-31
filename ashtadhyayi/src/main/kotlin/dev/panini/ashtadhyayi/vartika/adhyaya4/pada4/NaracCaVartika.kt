package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.49: नार, feminine नारी. */
object NaracCaVartika : TaddhitaAffixSutra(
    "vartika:4.4.49:narac-ca", "नराच्चेति वक्तव्यम्",
    "नर से उसके धर्म्य अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.DHARMYA), listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नर")
}
