package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.122 रेवतीजगतीहविष्याभ्यः प्रशस्ये: रेवत्य, जगत्य, हविष्य. */
object RevatijagatihavishyabhyahSutra : TaddhitaAffixSutra(
    "4.4.122", "रेवतीजगतीहविष्याभ्यः प्रशस्ये",
    "रेवती, जगती, हविष्या से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.PRASHASYA_ARTHA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("रेवती", "जगती", "हविष्या") && state.says(DerivationalEnvironment.CHANDAS)
}
