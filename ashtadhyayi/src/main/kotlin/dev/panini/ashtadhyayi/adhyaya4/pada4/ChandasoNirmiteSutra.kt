package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.93 छन्दसो निर्मिते: छन्दस्य. */
object ChandasoNirmiteSutra : TaddhitaAffixSutra(
    "4.4.93", "छन्दसो निर्मिते",
    "छन्दस् से उससे निर्मित के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.NIRMITA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("छन्दस्")
}
