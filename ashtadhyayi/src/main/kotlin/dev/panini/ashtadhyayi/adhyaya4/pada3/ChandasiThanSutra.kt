package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.19 छन्दसि ठञ्: वार्षिक. */
object ChandasiThanSutra : TaddhitaAffixSutra(
    "4.3.19", "छन्दसि ठञ्",
    "वर्षा से सूत्र के अर्थ में ठञ् होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), blocks = setOf("4.3.18", "4.4.110", "4.3.16", "4.2.114", "4.3.11"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वर्षा") && state.says(DerivationalEnvironment.CHANDAS)
}
