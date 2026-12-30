package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.65 सूत्राच्च कोपधात्: अष्टक, दशक, त्रिक. */
object SutraccaKopadhatSutra : TaddhitaLukSutra(
    "4.2.65", "सूत्राच्च कोपधात्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.ADHYAYANA_VEDANA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isKopadha() && state.says(DerivationalEnvironment.SUTRA_GRANTHA)
}
