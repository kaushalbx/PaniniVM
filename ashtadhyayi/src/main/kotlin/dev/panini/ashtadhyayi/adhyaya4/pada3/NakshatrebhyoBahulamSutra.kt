package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.37 नक्षत्रेभ्यो बहुलम्: रोहिण, रौहिण. */
object NakshatrebhyoBahulamSutra : TaddhitaLukSutra(
    "4.3.37", "नक्षत्रेभ्यो बहुलम्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् विकल्प से होता है।",
    setOf(DerivationalMeaning.JATA), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.NAKSHATRA)
}
