package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.48 अण् महिष्यादिभ्यः: माहिष, प्राजावत. */
object AnMahishyadibhyahSutra : TaddhitaAffixSutra(
    "4.4.48", "अण् महिष्यादिभ्यः",
    "महिषी, प्रजावती, प्रलेपिका, विलेपिका आदि से उसके धर्म्य के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.DHARMYA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("महिषी", "प्रजावती", "प्रलेपिका", "विलेपिका", "अनुलेपिका", "पुरोहित")
}
