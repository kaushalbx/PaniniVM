package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.136 बिल्वादिभ्योऽण्: बैल्व, गौधूम, मौद्ग. */
object BilvadibhyonSutra : TaddhitaAffixSutra(
    "4.3.136", "बिल्वादिभ्योऽण्",
    "बिल्व, व्रीहि, काण्ड, मुद्ग आदि से प्रकृत अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("अण्"), blocks = setOf("4.3.135"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("बिल्व", "व्रीहि", "काण्ड", "मुद्ग", "मसूर", "गोधूम", "इक्षु", "वेणु", "गवेधुका", "कर्पासी", "पाटली", "कर्कन्धू", "कुटीर")
}
