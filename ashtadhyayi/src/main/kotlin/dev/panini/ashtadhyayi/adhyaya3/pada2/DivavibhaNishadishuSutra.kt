package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.21 दिवाविभानिशाप्रभाभास्कारान्तानन्तादिबहुनान्दीकिंलिपिलिबिबलिभक्तिकर्तृचित्रक्षेत्रसंख्याजङ्घाबाह्वहर्यत्तद्धनुररुष्षु: दिवाकर, विभाकर, निशाकर. */
object DivavibhaNishadishuSutra : KrtAffixSutra(
    "3.2.21", "दिवाविभानिशाप्रभाभास्कारान्तानन्तादिबहुनान्दीकिंलिपिलिबिबलिभक्तिकर्तृचित्रक्षेत्रसंख्याजङ्घाबाह्वहर्यत्तद्धनुररुष्षु",
    "दिवा आदि उपपद रहते कृ से ट होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ट"),
) {
    override fun applies(it: KrtAsk) = it.root("कृ") && it.up("दिवा", "विभा", "निशा", "प्रभा", "भास्", "कार", "अन्त", "अनन्त", "आदि", "बहु", "नान्दी", "लिपि", "लिबि", "बलि", "भक्ति", "कर्तृ", "चित्र", "क्षेत्र",
        "एक", "द्वि", "त्रि", "जङ्घा", "बाहु")
}
