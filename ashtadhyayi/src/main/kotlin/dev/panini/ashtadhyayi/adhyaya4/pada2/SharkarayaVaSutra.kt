package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.83 शर्कराया वा. */
object SharkarayaVaSutra : TaddhitaLukSutra(
    "4.2.83", "शर्कराया वा",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् विकल्प से होता है।",
    TaddhitaArtha.caturartha, vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("शर्करा") && affix.upadesha == "अण्"
}
