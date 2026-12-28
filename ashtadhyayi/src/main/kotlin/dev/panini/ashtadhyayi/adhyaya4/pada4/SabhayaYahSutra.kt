package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.105 सभाया यः: सभ्य. */
object SabhayaYahSutra : TaddhitaAffixSutra(
    "4.4.105", "सभाया यः",
    "सभा से तत्र साधु अर्थ में य होता है।",
    setOf(DerivationalMeaning.TATRA_SADHU), listOf("य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सभा")
}
