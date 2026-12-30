package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.102 शरद्वच्छुनकदर्भाद् भृगुवत्साग्रायणेषु: शारद्वतायन, शौनकायन, दार्भायण, दार्भि, शारद्वत. */
object SharadvacchunakadarbhadSutra : TaddhitaAffixSutra(
    "4.1.102", "शरद्वच्छुनकदर्भाद् भृगुवत्साग्रायणेषु",
    "शरद्वत्, शुनक, दर्भ से सूत्र के अर्थ में फक् होता है।",
    setOf(DerivationalMeaning.GOTRA), listOf("फक्"), blocks = setOf("4.1.95", "4.1.92", "4.1.104"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शरद्वत्", "शुनक", "दर्भ") && state.says(DerivationalEnvironment.GOTRA_VISHESHA)
}
