package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.54 द्विगोः ष्ठंश्च: द्व्याढकिक, द्व्याढकीन, द्व्याढक, द्विपात्रिक, द्विपात्रीण, द्विपात्र. */
object DvigohShthamshcaSutra : TaddhitaAffixSutra(
    "5.1.54", "द्विगोः ष्ठंश्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ष्ठन् और ख विकल्प से होता है।",
    setOf(DerivationalMeaning.SAMBHAVATI_PACATI), listOf("ष्ठन्", "ख"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.DVIGU) && listOf("आढक", "आचित", "पात्र").any(stem::endsWith)
}
