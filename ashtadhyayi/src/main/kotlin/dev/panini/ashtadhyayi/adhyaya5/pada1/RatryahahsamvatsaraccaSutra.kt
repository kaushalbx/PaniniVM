package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.87 रात्र्यहःसंवत्सराच्च: द्विरात्रीण, द्वैरात्रिक, द्विसंवत्सरीण, द्विसांवत्सरिक. */
object RatryahahsamvatsaraccaSutra : TaddhitaAffixSutra(
    "5.1.87", "रात्र्यहःसंवत्सराच्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ख विकल्प से होता है।",
    setOf(DerivationalMeaning.NIRVRTTA, DerivationalMeaning.ADHISHTADI), listOf("ख"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.DVIGU) && listOf("रात्र", "रात्रि", "अह", "अहन्", "संवत्सर").any(stem::endsWith)
}
