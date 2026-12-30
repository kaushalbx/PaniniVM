package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.81 जनपदे लुप्: पञ्चाल, कुरु, अङ्ग. */
object JanapadeLupSutra : TaddhitaLukSutra(
    "4.2.81", "जनपदे लुप्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    TaddhitaArtha.caturartha,
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.JANAPADA_DESHA)
}
