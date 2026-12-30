package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.16 विसारिणो मत्स्ये: वैसारिण. */
object VisarinoMatsyeSutra : TaddhitaAffixSutra(
    "5.4.16", "विसारिणो मत्स्ये",
    "विसारिन् से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("विसारिन्") && state.says(DerivationalEnvironment.MATSYA)
}
