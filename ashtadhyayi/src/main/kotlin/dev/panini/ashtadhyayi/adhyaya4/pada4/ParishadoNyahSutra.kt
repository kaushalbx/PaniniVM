package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.101 परिषदो ण्यः: पारिषद्य; पारिषद by splitting the sūtra (Kāśikā). */
object ParishadoNyahSutra : TaddhitaAffixSutra(
    "4.4.101", "परिषदो ण्यः",
    "परिषद् से साधु अर्थ में ण्य, और योगविभाग से ण होता है।",
    setOf(DerivationalMeaning.TATRA_SADHU), listOf("ण्य", "ण"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परिषद्")
}
