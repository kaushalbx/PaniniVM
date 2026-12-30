package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.72 मतोश्च बह्वजङ्गात्: ऐषुकावत, सैध्रकावत. */
object MatoshcaBahvajangatSutra : TaddhitaAffixSutra(
    "4.2.72", "मतोश्च बह्वजङ्गात्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    TaddhitaArtha.caturartha, listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = listOf("वत्", "मत्").any(stem::endsWith) && stem.svaraCount() > 3
}
