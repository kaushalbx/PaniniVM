package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.163 फले लुक्: आमलक, कुवल, बदर. */
object PhaleLukSutra : TaddhitaLukSutra(
    "4.3.163", "फले लुक्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.PHALA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = affix.createdBySutra == "4.3.134"
}
