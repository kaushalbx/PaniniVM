package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.54 शलालुनोऽन्यतरस्याम्: शलालुक, शालालुक. */
object ShalalunonyatarasyamSutra : TaddhitaAffixSutra(
    "4.4.54", "शलालुनोऽन्यतरस्याम्",
    "शलालु से प्रकृत अर्थ में ष्ठन् विकल्प से होता है।",
    setOf(DerivationalMeaning.PANYA), listOf("ष्ठन्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शलालु")
}
