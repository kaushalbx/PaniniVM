package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.119 ओर्देशे ठञ्: नैषादकर्षुक, शाबरजम्बुक. */
object OrdesheThanSutra : TaddhitaAffixSutra(
    "4.2.119", "ओर्देशे ठञ्",
    "निषादकर्षू, शबरजम्बू से शैषिक अर्थ में ठञ् होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("निषादकर्षू", "शबरजम्बू")
}
