package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.26 शूर्पादञन्यतरस्याम्: शौर्प, शौर्पिक. */
object ShurpadananyatarasyamSutra : TaddhitaAffixSutra(
    "5.1.26", "शूर्पादञन्यतरस्याम्",
    "शूर्प से प्रकृत अर्थ में अञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.KRITA), listOf("अञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शूर्प")
}
