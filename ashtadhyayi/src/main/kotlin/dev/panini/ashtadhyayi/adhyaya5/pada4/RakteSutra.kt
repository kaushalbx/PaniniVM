package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.32 रक्ते: लोहितक. */
object RakteSutra : TaddhitaAffixSutra(
    "5.4.32", "रक्ते",
    "लोहित से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("लोहित") && state.says(DerivationalEnvironment.RANGA_RAKTA)
}
