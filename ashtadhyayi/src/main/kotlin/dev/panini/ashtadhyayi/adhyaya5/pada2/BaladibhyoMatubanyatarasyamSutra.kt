package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.136 बलादिभ्यो मतुबन्यतरस्याम्: बलवत्, बलिन्, उत्साहवत्, उत्साहिन्. */
object BaladibhyoMatubanyatarasyamSutra : TaddhitaAffixSutra(
    "5.2.136", "बलादिभ्यो मतुबन्यतरस्याम्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में मतुप् और इनि होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("मतुँप्", "इनिँ"), vibhasha = true, blocks = setOf("5.2.115", "5.2.116"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(188)
}
