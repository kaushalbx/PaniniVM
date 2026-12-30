package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.88 द्विगोर्लुगनपत्ये: पञ्चकपाल, दशकपाल, द्विवेद, त्रिवेद. */
object DvigorluganapatyeSutra : TaddhitaLukSutra(
    "4.1.88", "द्विगोर्लुगनपत्ये",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    TaddhitaArtha.pragdivyatiya,
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.DVIGU)
}
