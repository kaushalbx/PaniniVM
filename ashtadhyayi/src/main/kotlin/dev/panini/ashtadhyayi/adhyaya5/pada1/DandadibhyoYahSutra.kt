package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.66 दण्डादिभ्यो यः: दण्ड्य, मुसल्य, अर्घ्य, वध्य. */
object DandadibhyoYahSutra : TaddhitaAffixSutra(
    "5.1.66", "दण्डादिभ्यो यः",
    "दण्डादि से अर्हति अर्थ में य होता है।",
    setOf(DerivationalMeaning.ARHATI), listOf("य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(152)
}
