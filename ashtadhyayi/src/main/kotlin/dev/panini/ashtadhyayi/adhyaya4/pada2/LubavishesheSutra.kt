package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.4 लुबविशेषे: पुष्य, कृत्तिका. */
object LubavishesheSutra : TaddhitaLukSutra(
    "4.2.4", "लुबविशेषे",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.NAKSHATRA_KALA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.AVISHESHA)
}
