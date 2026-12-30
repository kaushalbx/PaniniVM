package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.72 गत्यर्थाकर्मकश्लिषशीङ्स्थाऽऽसवसजनरुहजीर्यतिभ्यश्च: गतो देवदत्तो ग्रामम्, ग्लानः, उपश्लिष्टो गुरुम्, उपशयितः, उपस्थितः, उपासितः, अनूषितः, अनुजातः, आरूढः, अनुजीर्णः. */
object GatyarthakarmakaSutra : KrtAffixSutra(
    "3.4.72", "गत्यर्थाकर्मकश्लिषशीङ्स्थाऽऽसवसजनरुहजीर्यतिभ्यश्च",
    "गत्यर्थक, अकर्मक, श्लिष्, शी, स्था, आस्, वस्, जन्, रुह्, जॄ से क्त कर्ता में भी होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्त"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.affix == "क्त" && !it.says(DerivationalEnvironment.ADIKARMAN) && it.upapada == null && (it.root("गम्", "या", "व्रज्", "चल्", "श्लिष्", "शी", "स्था", "आस्", "वस्", "जन्", "रुह्", "जॄष्", "जॄ") || it.says(DerivationalEnvironment.AKARMAKA))
}
