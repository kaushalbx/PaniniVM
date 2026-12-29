package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.120 स्त्रीभ्यो ढक्: सौपर्णेय, वैनतेय. स्त्री here is a stem that ends in a feminine affix, which the caller names; दरद् (दारद) is none. क्रुञ्चा and कोकिला take अण् (vārttika). */
object StribhyoDhakSutra : TaddhitaAffixSutra(
    "4.1.120", "स्त्रीभ्यो ढक्",
    "स्त्रीप्रत्ययान्त से अपत्य अर्थ में ढक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढक्"), blocks = setOf("4.1.95", "4.1.112"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.sourceSuffixUpadeshas.any { it in setOf("टाप्", "डाप्", "चाप्", "ङीप्", "ङीष्", "ङीन्", "ऊङ्", "ति") } && !stem.isIn("क्रुञ्चा", "कोकिला")
}
