package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.31 वर्णे चानित्ये: लोहितक. */
object VarneCanityeSutra : TaddhitaAffixSutra(
    "5.4.31", "वर्णे चानित्ये",
    "लोहित से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("लोहित") && state.says(DerivationalEnvironment.ANITYA)
}
