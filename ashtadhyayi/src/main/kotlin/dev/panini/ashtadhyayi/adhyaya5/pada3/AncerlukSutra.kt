package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.30 अञ्चेर्लुक्: प्राक्/प्राच्, प्रत्यक्/प्रत्यच्. */
object AncerlukSutra : TaddhitaLukSutra(
    "5.3.30", "अञ्चेर्लुक्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = affix.upadesha == "अस्तातिँ" && stem.isIn("प्राच्", "प्रत्यच्", "उदच्", "अवाच्")
}
