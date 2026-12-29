package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.3.139 ओरञ्: दैवदारव, भाद्रदारव. */
object OranTaddhitaSutra : TaddhitaAffixSutra(
    "4.3.139", "ओरञ्",
    "सूत्र में कहे शब्दों से प्रकृत अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.last() == Svara.U
}
