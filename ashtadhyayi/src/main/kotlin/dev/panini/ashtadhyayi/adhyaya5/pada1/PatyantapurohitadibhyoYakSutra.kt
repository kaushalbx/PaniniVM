package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.128 पत्यन्तपुरोहितादिभ्यो यक्: सैनापत्य, पौरोहित्य, राज्य. */
object PatyantapurohitadibhyoYakSutra : TaddhitaAffixSutra(
    "5.1.128", "पत्यन्तपुरोहितादिभ्यो यक्",
    "पति-अन्त और पुरोहितादि से भाव-कर्म में यक् होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("यक्"), vibhasha = true, blocks = setOf("5.1.131"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("पति") || stem.inGana(166) || stem.isIn("पुरोहित", "राजन्")
}
