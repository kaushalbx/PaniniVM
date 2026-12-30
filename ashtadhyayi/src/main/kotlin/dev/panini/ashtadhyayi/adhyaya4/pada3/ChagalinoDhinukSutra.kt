package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.109 छगलिनो ढिनुक्: छागलेयिन्. */
object ChagalinoDhinukSutra : TaddhitaAffixSutra(
    "4.3.109", "छगलिनो ढिनुक्",
    "छगलिन् से सूत्र के अर्थ में ढिनुक् होता है।",
    setOf(DerivationalMeaning.PROKTA), listOf("ढिनुँक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("छगलिन्")
}
