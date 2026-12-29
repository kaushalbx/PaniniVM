package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.72 पारायणतुरायणचान्द्रायणं वर्तयति: पारायणिक, तौरायणिक, चान्द्रायणिक. */
object ParayanaturayanacandrayanamSutra : TaddhitaAffixSutra(
    "5.1.72", "पारायणतुरायणचान्द्रायणं वर्तयति",
    "पारायण, तुरायण, चान्द्रायण से उसे करने वाले के अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.VARTAYATI), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पारायण", "तुरायण", "चान्द्रायण")
}
