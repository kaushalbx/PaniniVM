package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.101 तस्मै प्रभवति सन्तापादिभ्यः: सान्तापिक, सान्नाहिक. */
object TasmaiPrabhavatiSutra : TaddhitaAffixSutra(
    "5.1.101", "तस्मै प्रभवति सन्तापादिभ्यः",
    "सन्ताप, सन्नाह, सङ्ग्राम, संयोग आदि से उसके लिए समर्थ के अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.TASMAI_PRABHAVATI), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सन्ताप", "सन्नाह", "सङ्ग्राम", "संयोग", "सम्पराय", "सम्पेष", "निष्पेष", "निसर्ग", "उपसर्ग", "प्रवास", "सङ्घात")
}
