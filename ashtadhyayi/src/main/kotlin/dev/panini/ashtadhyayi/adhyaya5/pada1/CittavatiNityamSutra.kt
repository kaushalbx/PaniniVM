package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.89 चित्तवति नित्यम्: द्विवर्ष. */
object CittavatiNityamSutra : TaddhitaLukSutra(
    "5.1.89", "चित्तवति नित्यम्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.NIRVRTTA, DerivationalMeaning.ADHISHTADI), blocks = setOf("5.1.88"),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.endsWith("वर्ष") && state.says(DerivationalEnvironment.DVIGU) && state.says(DerivationalEnvironment.CITTAVAT)
}
