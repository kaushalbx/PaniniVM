package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.2.71 ओरञ्: आरडव, काक्षतव, कार्कटेलव. */
object OranSutra : TaddhitaAffixSutra(
    "4.2.71", "ओरञ्",
    "सूत्र में कहे शब्दों से चातुरर्थिक अर्थ में अञ् होता है।",
    TaddhitaArtha.caturartha, listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.last() == Svara.U
}
