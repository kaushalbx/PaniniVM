package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.67 उदराट्ठगाद्यूने: औदरिक. */
object UdaratThagadyuneSutra : TaddhitaAffixSutra(
    "5.2.67", "उदराट्ठगाद्यूने",
    "उदर से पेटू के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.PRASITA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उदर")
}
