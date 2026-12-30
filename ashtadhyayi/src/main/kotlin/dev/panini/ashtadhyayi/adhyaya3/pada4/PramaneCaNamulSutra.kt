package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.51 प्रमाणे च: द्व्यङ्गुलोत्कर्षं खण्डिकां छिनत्ति, त्र्यङ्गुलोत्कर्षम्. */
object PramaneCaNamulSutra : KrtAffixSutra(
    "3.4.51", "प्रमाणे च",
    "लम्बाई का प्रमाण बताने में णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = (it.adhikarana || it.karana) && it.says(DerivationalEnvironment.PRAMANE)
}
