package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.59 ऋत्विग्दधृक्स्रग्दिगुष्णिगञ्चुयुजिक्रुञ्चां च: ऋत्विज्, दधृष्, स्रज्, दिश्, युज्; उष्णिह्, क्रुञ्च्; अञ्चु is in `AncuStems`. */
object RtvigdadhrkSutra : KrtAffixSutra(
    "3.2.59", "ऋत्विग्दधृक्स्रग्दिगुष्णिगञ्चुयुजिक्रुञ्चां च",
    "ऋत्विज् आदि क्विन् से सिद्ध होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR, DerivationalMeaning.KARMAN_ARTHA),
    affixes = listOf("क्विन्"),
) {
    override fun applies(it: KrtAsk) = it.meaning == DerivationalMeaning.KARTR && (it.up("ऋतु") && it.root("यज्") || it.upapada == null && (it.root("धृष्", "युज्", "क्रुञ्च्") || it.root("स्निह्") && it.pre == "उद्")) ||
        it.meaning == DerivationalMeaning.KARMAN_ARTHA && it.upapada == null && it.root("सृज्", "दिश्")

    override fun rootForm(ask: KrtAsk): String? = when {
        ask.root("यज्") -> "इज्"
        ask.root("धृष्") -> "दधृष्"
        ask.root("सृज्") -> "स्रज्"
        else -> null
    }

    override fun readyForm(ask: KrtAsk): String? = if (ask.root("स्निह्")) "उष्णिह्" else if (ask.root("क्रुञ्च्")) "क्रुञ्च्" else null
}
