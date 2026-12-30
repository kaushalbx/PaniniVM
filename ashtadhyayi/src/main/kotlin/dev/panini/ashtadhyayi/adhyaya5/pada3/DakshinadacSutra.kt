package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.36 दक्षिणादाच्: दक्षिणा, दक्षिणतः. */
object DakshinadacSutra : TaddhitaAffixSutra(
    "5.3.36", "दक्षिणादाच्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में आच् विकल्प से होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("आच्"), vibhasha = true, blocks = setOf("5.3.28", "5.3.27", "5.3.34", "5.3.35"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दक्षिण") && !state.says(DerivationalEnvironment.PANCAMYARTHA)
}
