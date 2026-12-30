package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.29 विभाषा कार्षापणसहस्राभ्याम्: द्विकार्षापण, द्विकार्षापणिक. */
object VibhashaKarshapanasahasrabhyamSutra : TaddhitaLukSutra(
    "5.1.29", "विभाषा कार्षापणसहस्राभ्याम्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् विकल्प से होता है।",
    TaddhitaArtha.arhiya, vibhasha = true, blocks = setOf("5.1.28"),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isAdhyardhaOrDvigu(state) && (stem.endsWith("कार्षापण") || stem.endsWith("सहस्र"))
}
