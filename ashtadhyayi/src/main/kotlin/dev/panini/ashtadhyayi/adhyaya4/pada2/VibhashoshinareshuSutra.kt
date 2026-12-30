package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.118 विभाषोशीनरेषु: आह्वजालिक, आह्वजालीय, सौदर्शनिक, सौदर्शनीय. */
object VibhashoshinareshuSutra : TaddhitaAffixSutra(
    "4.2.118", "विभाषोशीनरेषु",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ठञ् और ञिठ विकल्प से होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्", "ञिठ"), vibhasha = true, blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isVrddhaStem() && state.says(DerivationalEnvironment.USHINARA)
}
