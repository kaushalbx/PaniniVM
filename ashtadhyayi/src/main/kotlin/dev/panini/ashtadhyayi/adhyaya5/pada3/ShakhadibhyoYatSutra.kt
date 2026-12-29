package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.103 शाखादिभ्यो यत्: शाख्य, मुख्य, जघन्य, अग्र्य. */
object ShakhadibhyoYatSutra : TaddhitaAffixSutra(
    "5.3.103", "शाखादिभ्यो यत्",
    "शाखा आदि से उसके समान के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(191)
}
