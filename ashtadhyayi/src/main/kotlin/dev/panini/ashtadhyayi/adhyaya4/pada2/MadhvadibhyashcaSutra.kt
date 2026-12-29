package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.86 मध्वादिभ्यश्च: मधुमत्, बिसवत्, स्थाणुमत्. */
object MadhvadibhyashcaSutra : TaddhitaAffixSutra(
    "4.2.86", "मध्वादिभ्यश्च",
    "मधु, बिस, स्थाणु, मुष्टि आदि से चातुरर्थिक अर्थ में मतुँप् होता है।",
    TaddhitaArtha.caturartha, listOf("मतुँप्"), blocks = setOf("4.2.71"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मधु", "बिस", "स्थाणु", "मुष्टि", "इक्षु", "वेणु", "रम्य", "ऋक्ष", "कर्कन्धू", "शमी", "करीर", "हिम", "किसर", "सर्पण", "रुवत्", "पार्दाकी", "शर", "शर्याण", "आसन्दी", "शक्ति")
}
