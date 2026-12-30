package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.21 मुण्डमिश्रश्लक्ष्णलवणव्रतवस्त्रहलकलकृततूस्तेभ्यो णिच्: मुण्डयति, मिश्रयति, लवणयति, व्रतयति, संवस्त्रयति, हलयति, कलयति, वितूस्तयति केशान्. */
object MundamishraNicSutra : NamadhatuSutra(
    "3.1.21", "मुण्डमिश्रश्लक्ष्णलवणव्रतवस्त्रहलकलकृततूस्तेभ्यो णिच्",
    "मुण्ड आदि से करने अर्थ में णिच् होता है।",
    DerivationalMeaning.NAMA_KARANA, "णिच्",
) {
    override fun takes(stem: String, context: DerivationState) = stem in setOf("मुण्ड", "मिश्र", "श्लक्ष्ण", "लवण", "व्रत", "वस्त्र", "हल", "कल", "कृत", "तूस्त")
}
