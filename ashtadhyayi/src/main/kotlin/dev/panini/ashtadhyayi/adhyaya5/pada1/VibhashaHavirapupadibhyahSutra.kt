package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.4 विभाषा हविरपूपादिभ्यः: आमिक्ष्य, आमिक्षीय, पुरोडाश्य, पुरोडाशीय, अपूप्य, अपूपीय. */
object VibhashaHavirapupadibhyahSutra : TaddhitaAffixSutra(
    "5.1.4", "विभाषा हविरपूपादिभ्यः",
    "आमिक्षा, पुरोडाश, तण्डुल, अपूप आदि से प्रकृत अर्थ में यत् विकल्प से होता है।",
    setOf(DerivationalMeaning.HITA), listOf("यत्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आमिक्षा", "पुरोडाश", "तण्डुल", "अपूप", "ओदन", "पृथुक", "सूप", "किण्व", "प्रदीप", "मुसल", "कटक")
}
