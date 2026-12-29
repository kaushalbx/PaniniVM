package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.68 सस्येन परिजातः: सस्यक. */
object SasyenaParijatahSutra : TaddhitaAffixSutra(
    "5.2.68", "सस्येन परिजातः",
    "सस्य से उससे युक्त के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.PARIJATA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सस्य")
}
