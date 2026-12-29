package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.68 भक्तादणन्यतरस्याम्: भाक्त, भाक्तिक. */
object BhaktadananyatarasyamSutra : TaddhitaAffixSutra(
    "4.4.68", "भक्तादणन्यतरस्याम्",
    "भक्त से वह इसे नियत दिया जाता है के अर्थ में अण् विकल्प से होता है।",
    setOf(DerivationalMeaning.DIYATE_NIYUKTAM), listOf("अण्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("भक्त")
}
