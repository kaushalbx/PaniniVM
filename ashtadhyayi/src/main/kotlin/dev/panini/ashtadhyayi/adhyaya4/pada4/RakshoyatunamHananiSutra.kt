package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.121 रक्षोयातूनां हननी: रक्षस्य, यातव्य. */
object RakshoyatunamHananiSutra : TaddhitaAffixSutra(
    "4.4.121", "रक्षोयातूनां हननी",
    "रक्षस्, यातु से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.HANANI), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("रक्षस्", "यातु") && state.says(DerivationalEnvironment.CHANDAS)
}
