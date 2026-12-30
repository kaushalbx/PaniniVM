package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.6 बृहत्या आच्छादने: बृहतिक. */
object BrhatyaAcchadaneSutra : TaddhitaAffixSutra(
    "5.4.6", "बृहत्या आच्छादने",
    "बृहती से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("बृहती") && state.says(DerivationalEnvironment.ACCHADANA_VISHESHA)
}
