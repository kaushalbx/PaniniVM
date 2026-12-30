package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.99 जीविकार्थे चापण्ये: वासुदेव, शिव, विष्णु, हस्तिक. */
object JivikartheCapanyeSutra : TaddhitaLukSutra(
    "5.3.99", "जीविकार्थे चापण्ये",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.PRATIKRTI),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = affix.upadesha == "कन्" && state.says(DerivationalEnvironment.JIVIKARTHA)
}
