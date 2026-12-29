package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.17 शूलोखाद्यत्: शूल्य, उख्य. */
object ShulokhadyatSutra : TaddhitaAffixSutra(
    "4.2.17", "शूलोखाद्यत्",
    "शूल, उखा से प्रकृत अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.SAMSKRTA_BHAKSHA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शूल", "उखा")
}
