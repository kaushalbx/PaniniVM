package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.28 पूर्वाह्णापराह्णार्द्रामूलप्रदोषावस्कराद्वुन्: पूर्वाह्णक, अपराह्णक, आर्द्रक, मूलक, प्रदोषक, अवस्करक. */
object PurvahnaparahnardramulapradoshavasSutra : TaddhitaAffixSutra(
    "4.3.28", "पूर्वाह्णापराह्णार्द्रामूलप्रदोषावस्कराद्वुन्",
    "पूर्वाह्ण, अपराह्ण, आर्द्रा, मूल आदि से प्रकृत अर्थ में वुन् होता है।",
    setOf(DerivationalMeaning.JATA), listOf("वुन्"), blocks = setOf("4.2.114", "4.3.11", "4.3.16", "4.3.25"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्वाह्ण", "अपराह्ण", "आर्द्रा", "मूल", "प्रदोष", "अवस्कर")
}
