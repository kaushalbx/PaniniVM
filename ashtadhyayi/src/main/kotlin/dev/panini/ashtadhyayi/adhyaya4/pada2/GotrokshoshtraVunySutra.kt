package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.39 गोत्रोक्षोष्ट्रोरभ्रराजराजन्यराजपुत्रवत्समनुष्याजाद्वुञ्: औपगवक, राजक, मानुष्यक; वार्धक by its vārttika. */
object GotrokshoshtraVunySutra : TaddhitaAffixSutra(
    "4.2.39", "गोत्रोक्षोष्ट्रोरभ्रराजराजन्यराजपुत्रवत्समनुष्याजाद्वुञ्",
    "अपत्यवाची तथा उक्षन् आदि से समूह अर्थ में वुञ् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("वुञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.GOTRA) || stem.isIn("उक्षन्", "उष्ट्र", "उरभ्र", "राजन्", "राजन्य", "राजपुत्र", "वत्स", "मनुष्य", "अज", "वृद्ध")
}
