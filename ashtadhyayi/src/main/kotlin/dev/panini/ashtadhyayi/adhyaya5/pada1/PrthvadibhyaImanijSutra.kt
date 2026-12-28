package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.122 पृथ्वादिभ्य इमनिज्वा: प्रथिमन् / पार्थव / पृथुत्व. */
object PrthvadibhyaImanijSutra : TaddhitaAffixSutra(
    "5.1.122", "पृथ्वादिभ्य इमनिज्वा",
    "पृथ्वादि से भाव अर्थ में इमनिच् विकल्प से होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("इमनिँच्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(162)
}
