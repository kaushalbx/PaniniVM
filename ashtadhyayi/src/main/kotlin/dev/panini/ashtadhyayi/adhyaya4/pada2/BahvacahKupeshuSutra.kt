package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.73 बह्वचः कूपेषु: दैर्घवरत्र, कापिलवरत्र. */
object BahvacahKupeshuSutra : TaddhitaAffixSutra(
    "4.2.73", "बह्वचः कूपेषु",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    TaddhitaArtha.caturartha, listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.svaraCount() > 2 && state.says(DerivationalEnvironment.KUPA)
}
