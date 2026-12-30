package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.109 लुक् स्त्रियाम्: वतण्ड. */
object LukStriyamSutra : TaddhitaLukSutra(
    "4.1.109", "लुक् स्त्रियाम्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.GOTRA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("वतण्ड") && affix.upadesha == "यञ्" && state.says(DerivationalEnvironment.GOTRA_VISHESHA) && state.says(DerivationalEnvironment.STRI_APATYA)
}
