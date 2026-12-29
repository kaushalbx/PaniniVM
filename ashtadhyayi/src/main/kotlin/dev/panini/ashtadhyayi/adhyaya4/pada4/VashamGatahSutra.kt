package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.86 वशं गतः: वश्य. */
object VashamGatahSutra : TaddhitaAffixSutra(
    "4.4.86", "वशं गतः",
    "वश से उसमें गये हुए के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.GATA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वश")
}
