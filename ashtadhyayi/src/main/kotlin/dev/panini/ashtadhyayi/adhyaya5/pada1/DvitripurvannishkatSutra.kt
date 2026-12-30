package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.30 द्वित्रिपूर्वान्निष्कात्: द्विनिष्क, द्विनैष्किक, त्रिनिष्क, त्रिनैष्किक. */
object DvitripurvannishkatSutra : TaddhitaLukSutra(
    "5.1.30", "द्वित्रिपूर्वान्निष्कात्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् विकल्प से होता है।",
    TaddhitaArtha.arhiya, vibhasha = true, blocks = setOf("5.1.28"),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("द्विनिष्क", "त्रिनिष्क", "बहुनिष्क")
}
