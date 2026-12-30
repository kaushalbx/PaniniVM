package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.64 प्रोक्ताल्लुक्: पाणिनीय, आपिशल. */
object ProktallukSutra : TaddhitaLukSutra(
    "4.2.64", "प्रोक्ताल्लुक्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.ADHYAYANA_VEDANA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.PROKTA_ANTA)
}
