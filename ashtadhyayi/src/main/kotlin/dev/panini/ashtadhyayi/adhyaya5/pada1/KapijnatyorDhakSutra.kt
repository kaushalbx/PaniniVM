package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.127 कपिज्ञात्योर्ढक्: कापेय, ज्ञातेय. */
object KapijnatyorDhakSutra : TaddhitaAffixSutra(
    "5.1.127", "कपिज्ञात्योर्ढक्",
    "कपि और ज्ञाति से भाव-कर्म में ढक् होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("ढक्"), vibhasha = true, blocks = setOf("5.1.131"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कपि", "ज्ञाति")
}
