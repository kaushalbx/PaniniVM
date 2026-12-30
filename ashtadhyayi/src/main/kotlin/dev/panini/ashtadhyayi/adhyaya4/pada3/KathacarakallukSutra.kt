package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.107 कठचरकाल्लुक्: कठ, चरक, चारक. */
object KathacarakallukSutra : TaddhitaLukSutra(
    "4.3.107", "कठचरकाल्लुक्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.PROKTA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("कठ", "चरक") && state.says(DerivationalEnvironment.CHANDAS)
}
