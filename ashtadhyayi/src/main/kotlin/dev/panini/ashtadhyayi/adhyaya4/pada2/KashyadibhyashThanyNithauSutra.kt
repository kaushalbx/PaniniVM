package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.116 काश्यादिभ्यष्ठञ्ञिठौ: काशिक, चैदिक. The two affixes differ only in the feminine (काशिकी, काशिका), so ठञ् is given here. */
object KashyadibhyashThanyNithauSutra : TaddhitaAffixSutra(
    "4.2.116", "काश्यादिभ्यष्ठञ्ञिठौ",
    "काश्यादि से शैषिक अर्थों में ठञ् और ञिठ होते हैं।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = !stem.madeWith("इञ्") && stem.isIn("काशि", "काशी", "चेदि", "संज्ञा", "संवाह", "अच्युत", "मोहमान", "शकुलाद", "हस्तिकर्षू", "कुदामन्", "हिरण्य", "करण", "गोधाशन", "भौरिकि", "भौलिङ्गि", "अरिन्दम", "सर्वमित्र", "साधुमित्र", "दासमित्र", "दासग्राम", "सौधावतान", "युवराज", "उपराज", "सिन्धुमित्र", "देवराज")
}
