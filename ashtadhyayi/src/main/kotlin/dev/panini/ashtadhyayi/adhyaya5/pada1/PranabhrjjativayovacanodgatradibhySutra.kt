package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.129 प्राणभृज्जातिवयोवचनोद्गात्रादिभ्योऽञ्: आश्व, अश्वत्व, कौमार, कुमारत्व, औद्गात्र, उद्गातृत्व. */
object PranabhrjjativayovacanodgatradibhySutra : TaddhitaAffixSutra(
    "5.1.129", "प्राणभृज्जातिवयोवचनोद्गात्रादिभ्योऽञ्",
    "अश्व, उष्ट्र, कुमार, किशोर आदि से प्रकृत अर्थ में अञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("अञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अश्व", "उष्ट्र", "कुमार", "किशोर", "कलभ", "उद्गातृ", "उन्नेतृ", "प्रतिहर्तृ", "होतृ", "पोतृ", "अध्वर्यु")
}
