package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.38 उत्तराच्च: उत्तरा, उत्तराहि. */
object UttaraccaSutra : TaddhitaAffixSutra(
    "5.3.38", "उत्तराच्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में आच् और आहि विकल्प से होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("आच्", "आहि"), vibhasha = true, blocks = setOf("5.3.28", "5.3.27", "5.3.34", "5.3.35"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उत्तर") && state.says(DerivationalEnvironment.DURA) && !state.says(DerivationalEnvironment.PANCAMYARTHA)
}
