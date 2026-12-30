package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.14 कष्टाय क्रमणे: कष्टायते; with the vārttika सत्रायते, कक्षायते, कृच्छ्रायते, गहनायते. */
object KashtayaKramaneSutra : NamadhatuSutra(
    "3.1.14", "कष्टाय क्रमणे",
    "कष्ट आदि से कुटिल प्रवृत्ति में क्यङ् होता है।",
    DerivationalMeaning.KRAMANA, "क्यङ्",
) {
    override fun takes(stem: String, context: DerivationState) = stem in setOf("कष्ट", "सत्र", "कक्ष", "कृच्छ्र", "गहन")
}
