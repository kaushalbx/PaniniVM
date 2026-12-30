package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.37 आहि च दूरे: दक्षिणाहि, दक्षिणा, दक्षिणतः. */
object AhiCaDureSutra : TaddhitaAffixSutra(
    "5.3.37", "आहि च दूरे",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में आहि विकल्प से होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("आहि"), vibhasha = true, blocks = setOf("5.3.28", "5.3.27", "5.3.34", "5.3.35", "5.3.36"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दक्षिण") && state.says(DerivationalEnvironment.DURA) && !state.says(DerivationalEnvironment.PANCAMYARTHA)
}
