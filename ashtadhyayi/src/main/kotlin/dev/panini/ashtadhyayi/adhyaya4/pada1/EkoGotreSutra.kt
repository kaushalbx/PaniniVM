package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.SutraType

/** 4.1.93 एको गोत्रे: गार्ग्य, औपगव. */
object EkoGotreSutra : TaddhitaAtideshaSutra(
    "4.1.93", "एको गोत्रे",
    "सूत्र में कहे शब्दों में यह अर्थ दूसरे अर्थ के समान माना जाता है।",
    setOf(DerivationalMeaning.GOTRA), DerivationalMeaning.EKA_GOTRA, blocks = setOf("4.1.95", "4.1.101"), type = SutraType.NISHEDHA,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isGotra()
}
